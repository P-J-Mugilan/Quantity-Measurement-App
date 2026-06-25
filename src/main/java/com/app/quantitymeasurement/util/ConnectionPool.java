package com.app.quantitymeasurement.util;

import com.app.quantitymeasurement.exception.DatabaseException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
    private final String url;
    private final String username;
    private final String password;
    private final String driver;
    private final int maxPoolSize;
    private final int timeout;
    private final List<Connection> freeConnections;
    private final List<Connection> activeConnections;

    public ConnectionPool(ApplicationConfig config) {
        this.url = config.getProperty("db.url");
        this.username = config.getProperty("db.username");
        this.password = config.getProperty("db.password");
        this.driver = config.getProperty("db.driver");
        this.maxPoolSize = Integer.parseInt(config.getProperty("db.pool.size", "5"));
        this.timeout = Integer.parseInt(config.getProperty("db.pool.timeout", "5000"));
        
        this.freeConnections = new ArrayList<>();
        this.activeConnections = new ArrayList<>();
        
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new DatabaseException("Database driver class not found: " + driver, e);
        }
        
        initializePool();
    }

    private synchronized void initializePool() {
        try {
            for (int i = 0; i < maxPoolSize; i++) {
                Connection conn = createConnection();
                freeConnections.add(conn);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to initialize database connection pool", e);
        }
    }

    private Connection createConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    public synchronized Connection getConnection() {
        long startTime = System.currentTimeMillis();
        while (freeConnections.isEmpty()) {
            if (activeConnections.size() >= maxPoolSize) {
                try {
                    long elapsed = System.currentTimeMillis() - startTime;
                    long waitTime = timeout - elapsed;
                    if (waitTime <= 0) {
                        throw new DatabaseException("Connection pool limit reached and timeout expired");
                    }
                    wait(waitTime);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new DatabaseException("Interrupted while waiting for connection", e);
                }
            } else {
                try {
                    Connection conn = createConnection();
                    freeConnections.add(conn);
                } catch (SQLException e) {
                    throw new DatabaseException("Failed to grow connection pool", e);
                }
            }
        }
        
        Connection conn = freeConnections.remove(freeConnections.size() - 1);
        try {
            if (conn.isClosed()) {
                conn = createConnection();
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to refresh closed connection", e);
        }
        activeConnections.add(conn);
        return conn;
    }

    public synchronized void releaseConnection(Connection conn) {
        if (conn != null) {
            activeConnections.remove(conn);
            freeConnections.add(conn);
            notifyAll();
        }
    }

    public synchronized int getPoolSize() {
        return freeConnections.size() + activeConnections.size();
    }

    public synchronized int getActiveConnectionsCount() {
        return activeConnections.size();
    }

    public synchronized void closePool() {
        for (Connection conn : freeConnections) {
            try { conn.close(); } catch (SQLException e) {}
        }
        freeConnections.clear();
        for (Connection conn : activeConnections) {
            try { conn.close(); } catch (SQLException e) {}
        }
        activeConnections.clear();
    }
}
