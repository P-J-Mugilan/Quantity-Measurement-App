package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.unit.IMeasurable;
import com.app.quantitymeasurement.exception.DatabaseException;
import com.app.quantitymeasurement.util.ConnectionPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QuantityMeasurementDatabaseRepository implements IQuantityMeasurementRepository {
    private static final Logger logger = LoggerFactory.getLogger(QuantityMeasurementDatabaseRepository.class);
    private final ConnectionPool connectionPool;

    public QuantityMeasurementDatabaseRepository(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    @Override
    public void save(QuantityMeasurementEntity entity) {
        String sql = "INSERT INTO quantity_measurement_entity (" +
                "operation_type, first_value, first_unit, second_value, second_unit, " +
                "target_unit, result, result_unit, has_error, error_message) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet generatedKeys = null;
        try {
            conn = connectionPool.getConnection();
            conn.setAutoCommit(false);
            
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, entity.getOperationType());
            stmt.setDouble(2, entity.getFirstValue());
            stmt.setString(3, entity.getFirstUnit());
            
            if (entity.getSecondUnit() != null) {
                stmt.setDouble(4, entity.getSecondValue());
                stmt.setString(5, entity.getSecondUnit());
            } else {
                stmt.setNull(4, Types.DOUBLE);
                stmt.setNull(5, Types.VARCHAR);
            }
            
            if (entity.getTargetUnit() != null) {
                stmt.setString(6, entity.getTargetUnit());
            } else {
                stmt.setNull(6, Types.VARCHAR);
            }
            
            stmt.setDouble(7, entity.getResult());
            
            if (entity.getResultUnit() != null) {
                stmt.setString(8, entity.getResultUnit());
            } else {
                stmt.setNull(8, Types.VARCHAR);
            }
            
            stmt.setBoolean(9, entity.isHasError());
            
            if (entity.getErrorMessage() != null) {
                stmt.setString(10, entity.getErrorMessage());
            } else {
                stmt.setNull(10, Types.VARCHAR);
            }
            
            stmt.executeUpdate();
            
            generatedKeys = stmt.getGeneratedKeys();
            int insertedId = -1;
            if (generatedKeys.next()) {
                insertedId = generatedKeys.getInt(1);
            }
            
            // Log history audit
            String historySql = "INSERT INTO quantity_measurement_history (measurement_id, action_type) VALUES (?, ?)";
            try (PreparedStatement histStmt = conn.prepareStatement(historySql)) {
                histStmt.setInt(1, insertedId);
                histStmt.setString(2, entity.isHasError() ? "FAILED_OP" : "SUCCESS_OP");
                histStmt.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    logger.error("Transaction rollback failed", ex);
                }
            }
            throw new DatabaseException("Failed to save quantity measurement record", e);
        } finally {
            closeResources(generatedKeys, stmt, conn);
        }
    }

    @Override
    public List<QuantityMeasurementEntity> getAllMeasurements() {
        String sql = "SELECT * FROM quantity_measurement_entity";
        return queryEntities(sql);
    }

    @Override
    public List<QuantityMeasurementEntity> getMeasurementsByOperation(String operationType) {
        String sql = "SELECT * FROM quantity_measurement_entity WHERE operation_type = ?";
        return queryEntities(sql, operationType);
    }

    @Override
    public List<QuantityMeasurementEntity> getMeasurementsByType(String measurementType) {
        List<QuantityMeasurementEntity> all = getAllMeasurements();
        List<QuantityMeasurementEntity> filtered = new ArrayList<>();
        for (QuantityMeasurementEntity e : all) {
            if (e.getFirstUnit() != null) {
                try {
                    IMeasurable unit = IMeasurable.getUnitInstanceByName(e.getFirstUnit());
                    if (unit.getMeasurementType().equalsIgnoreCase(measurementType)) {
                        filtered.add(e);
                    }
                } catch (Exception ex) {
                    // ignore
                }
            }
        }
        return filtered;
    }

    @Override
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) FROM quantity_measurement_entity";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = connectionPool.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (SQLException e) {
            throw new DatabaseException("Failed to query total measurements count", e);
        } finally {
            closeResources(rs, stmt, conn);
        }
    }

    @Override
    public void deleteAll() {
        String sql = "DELETE FROM quantity_measurement_entity";
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = connectionPool.getConnection();
            conn.setAutoCommit(false);
            stmt = conn.prepareStatement(sql);
            stmt.executeUpdate();
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {}
            }
            throw new DatabaseException("Failed to delete measurements from DB", e);
        } finally {
            closeResources(null, stmt, conn);
        }
    }

    @Override
    public String getPoolStatistics() {
        return "Pool size: " + connectionPool.getPoolSize() + ", Active connections: " + connectionPool.getActiveConnectionsCount();
    }

    @Override
    public void releaseResources() {
        connectionPool.closePool();
    }

    private List<QuantityMeasurementEntity> queryEntities(String sql, Object... params) {
        List<QuantityMeasurementEntity> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = connectionPool.getConnection();
            stmt = conn.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }
            rs = stmt.executeQuery();
            while (rs.next()) {
                QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
                entity.setId(rs.getInt("id"));
                entity.setOperationType(rs.getString("operation_type"));
                entity.setFirstValue(rs.getDouble("first_value"));
                entity.setFirstUnit(rs.getString("first_unit"));
                
                double secVal = rs.getDouble("second_value");
                if (!rs.wasNull()) {
                    entity.setSecondValue(secVal);
                }
                
                String secUnit = rs.getString("second_unit");
                if (!rs.wasNull()) {
                    entity.setSecondUnit(secUnit);
                }
                
                String targetUnit = rs.getString("target_unit");
                if (!rs.wasNull()) {
                    entity.setTargetUnit(targetUnit);
                }
                
                entity.setResult(rs.getDouble("result"));
                entity.setResultUnit(rs.getString("result_unit"));
                entity.setHasError(rs.getBoolean("has_error"));
                entity.setErrorMessage(rs.getString("error_message"));
                
                list.add(entity);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Failed to execute query", e);
        } finally {
            closeResources(rs, stmt, conn);
        }
        return list;
    }

    private void closeResources(ResultSet rs, Statement stmt, Connection conn) {
        if (rs != null) {
            try { rs.close(); } catch (SQLException e) {}
        }
        if (stmt != null) {
            try { stmt.close(); } catch (SQLException e) {}
        }
        if (conn != null) {
            connectionPool.releaseConnection(conn);
        }
    }
}
