package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.entity.AppendableObjectOutputStream;
import com.app.quantitymeasurement.unit.IMeasurable;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QuantityMeasurementCacheRepository implements IQuantityMeasurementRepository {
    private static final Logger logger = LoggerFactory.getLogger(QuantityMeasurementCacheRepository.class);
    private static QuantityMeasurementCacheRepository instance;
    private final List<QuantityMeasurementEntity> cache;
    private static final String FILE_PATH = "measurements_cache.ser";

    private QuantityMeasurementCacheRepository() {
        this.cache = new ArrayList<>();
        loadFromDisk();
    }

    public static synchronized QuantityMeasurementCacheRepository getInstance() {
        if (instance == null) {
            instance = new QuantityMeasurementCacheRepository();
        }
        return instance;
    }

    public synchronized void clear() {
        cache.clear();
        File file = new File(FILE_PATH);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override
    public synchronized void save(QuantityMeasurementEntity entity) {
        cache.add(entity);
        saveToDisk(entity);
    }

    @Override
    public synchronized List<QuantityMeasurementEntity> getAllMeasurements() {
        return new ArrayList<>(cache);
    }

    @Override
    public synchronized List<QuantityMeasurementEntity> getMeasurementsByOperation(String operationType) {
        List<QuantityMeasurementEntity> list = new ArrayList<>();
        for (QuantityMeasurementEntity e : cache) {
            if (e.getOperationType().equalsIgnoreCase(operationType)) {
                list.add(e);
            }
        }
        return list;
    }

    @Override
    public synchronized List<QuantityMeasurementEntity> getMeasurementsByType(String measurementType) {
        List<QuantityMeasurementEntity> list = new ArrayList<>();
        for (QuantityMeasurementEntity e : cache) {
            if (e.getFirstUnit() != null) {
                try {
                    IMeasurable unit = IMeasurable.getUnitInstanceByName(e.getFirstUnit());
                    if (unit.getMeasurementType().equalsIgnoreCase(measurementType)) {
                        list.add(e);
                    }
                } catch (Exception ex) {
                    // ignore
                }
            }
        }
        return list;
    }

    @Override
    public synchronized int getTotalCount() {
        return cache.size();
    }

    @Override
    public synchronized void deleteAll() {
        clear();
    }

    private void saveToDisk(QuantityMeasurementEntity entity) {
        File file = new File(FILE_PATH);
        boolean append = file.exists() && file.length() > 0;
        try (FileOutputStream fos = new FileOutputStream(file, append);
             ObjectOutputStream oos = append ? new AppendableObjectOutputStream(fos) : new ObjectOutputStream(fos)) {
            oos.writeObject(entity);
        } catch (IOException e) {
            logger.error("Failed to save entities to disk", e);
        }
    }

    private void loadFromDisk() {
        File file = new File(FILE_PATH);
        if (!file.exists() || file.length() == 0) {
            return;
        }
        try (FileInputStream fis = new FileInputStream(file);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            while (true) {
                try {
                    QuantityMeasurementEntity entity = (QuantityMeasurementEntity) ois.readObject();
                    cache.add(entity);
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            file.delete();
        }
    }
}
