package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.exception.DatabaseException;
import com.app.quantitymeasurement.util.ApplicationConfig;
import com.app.quantitymeasurement.util.ConnectionPool;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementDatabaseRepositoryTest {

    private ConnectionPool connectionPool;
    private QuantityMeasurementDatabaseRepository repository;

    @BeforeEach
    public void setUp() {
        ApplicationConfig config = ApplicationConfig.getInstance();
        connectionPool = new ConnectionPool(config);
        repository = new QuantityMeasurementDatabaseRepository(connectionPool);
        repository.deleteAll();
    }

    @AfterEach
    public void tearDown() {
        if (repository != null) {
            repository.deleteAll();
            repository.releaseResources();
        }
    }

    @Test
    public void testSaveAndRetrieve_SingleRecord() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.setOperationType("CONVERT");
        entity.setFirstValue(12.0);
        entity.setFirstUnit("INCHES");
        entity.setTargetUnit("FEET");
        entity.setResult(1.0);
        entity.setResultUnit("FEET");
        entity.setHasError(false);

        repository.save(entity);

        List<QuantityMeasurementEntity> list = repository.getAllMeasurements();
        assertEquals(1, list.size());
        
        QuantityMeasurementEntity retrieved = list.get(0);
        assertEquals("CONVERT", retrieved.getOperationType());
        assertEquals(12.0, retrieved.getFirstValue());
        assertEquals("INCHES", retrieved.getFirstUnit());
        assertEquals("FEET", retrieved.getTargetUnit());
        assertEquals(1.0, retrieved.getResult());
        assertEquals("FEET", retrieved.getResultUnit());
        assertFalse(retrieved.isHasError());
        assertNull(retrieved.getErrorMessage());
    }

    @Test
    public void testSaveAndRetrieve_FailedRecord() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.setOperationType("ADD");
        entity.setFirstValue(12.0);
        entity.setFirstUnit("INCHES");
        entity.setSecondValue(2.0);
        entity.setSecondUnit("FEET");
        entity.setTargetUnit("YARDS");
        entity.setResult(0.0);
        entity.setResultUnit("YARDS");
        entity.setHasError(true);
        entity.setErrorMessage("Arithmetic Error");

        repository.save(entity);

        List<QuantityMeasurementEntity> list = repository.getAllMeasurements();
        assertEquals(1, list.size());

        QuantityMeasurementEntity retrieved = list.get(0);
        assertEquals("ADD", retrieved.getOperationType());
        assertTrue(retrieved.isHasError());
        assertEquals("Arithmetic Error", retrieved.getErrorMessage());
    }

    @Test
    public void testGetMeasurementsByOperation() {
        QuantityMeasurementEntity e1 = new QuantityMeasurementEntity();
        e1.setOperationType("ADD");
        e1.setFirstValue(1.0);
        e1.setFirstUnit("INCHES");
        e1.setResult(1.0);
        
        QuantityMeasurementEntity e2 = new QuantityMeasurementEntity();
        e2.setOperationType("CONVERT");
        e2.setFirstValue(2.0);
        e2.setFirstUnit("FEET");
        e2.setResult(2.0);

        repository.save(e1);
        repository.save(e2);

        List<QuantityMeasurementEntity> addOps = repository.getMeasurementsByOperation("ADD");
        assertEquals(1, addOps.size());
        assertEquals("ADD", addOps.get(0).getOperationType());

        List<QuantityMeasurementEntity> convertOps = repository.getMeasurementsByOperation("CONVERT");
        assertEquals(1, convertOps.size());
        assertEquals("CONVERT", convertOps.get(0).getOperationType());
    }

    @Test
    public void testGetMeasurementsByType() {
        QuantityMeasurementEntity lengthEntity = new QuantityMeasurementEntity();
        lengthEntity.setOperationType("CONVERT");
        lengthEntity.setFirstValue(1.0);
        lengthEntity.setFirstUnit("FEET"); // Length category
        lengthEntity.setResult(12.0);
        lengthEntity.setResultUnit("INCHES");

        QuantityMeasurementEntity tempEntity = new QuantityMeasurementEntity();
        tempEntity.setOperationType("CONVERT");
        tempEntity.setFirstValue(0.0);
        tempEntity.setFirstUnit("CELSIUS"); // Temperature category
        tempEntity.setResult(32.0);
        tempEntity.setResultUnit("FAHRENHEIT");

        repository.save(lengthEntity);
        repository.save(tempEntity);

        List<QuantityMeasurementEntity> lengths = repository.getMeasurementsByType("LENGTH");
        assertEquals(1, lengths.size());
        assertEquals("FEET", lengths.get(0).getFirstUnit());

        List<QuantityMeasurementEntity> temps = repository.getMeasurementsByType("TEMPERATURE");
        assertEquals(1, temps.size());
        assertEquals("CELSIUS", temps.get(0).getFirstUnit());
    }

    @Test
    public void testGetTotalCountAndClear() {
        assertEquals(0, repository.getTotalCount());

        QuantityMeasurementEntity e1 = new QuantityMeasurementEntity();
        e1.setOperationType("CONVERT");
        e1.setFirstValue(1.0);
        e1.setFirstUnit("INCHES");
        e1.setResult(1.0);

        repository.save(e1);
        assertEquals(1, repository.getTotalCount());

        repository.deleteAll();
        assertEquals(0, repository.getTotalCount());
    }

    @Test
    public void testGetPoolStatistics() {
        String stats = repository.getPoolStatistics();
        assertNotNull(stats);
        assertTrue(stats.contains("Pool size"));
        assertTrue(stats.contains("Active connections"));
    }
}
