package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import java.util.List;

public interface IQuantityMeasurementRepository {
    void save(QuantityMeasurementEntity entity);
    List<QuantityMeasurementEntity> getAllMeasurements();
    
    // Enhanced query methods for JDBC persistence (UC16)
    List<QuantityMeasurementEntity> getMeasurementsByOperation(String operationType);
    List<QuantityMeasurementEntity> getMeasurementsByType(String measurementType);
    int getTotalCount();
    void deleteAll();
    
    default String getPoolStatistics() {
        return "Pool size: 0, Active connections: 0";
    }
    
    default void releaseResources() {
        // No resources to clean up in default cache repositories
    }
}
