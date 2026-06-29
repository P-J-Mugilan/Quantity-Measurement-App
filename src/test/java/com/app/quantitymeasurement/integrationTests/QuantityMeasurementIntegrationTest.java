package com.app.quantitymeasurement.integrationTests;

import com.app.quantitymeasurement.controller.QuantityMeasurementController;
import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.repository.QuantityMeasurementDatabaseRepository;
import com.app.quantitymeasurement.services.QuantityMeasurementServiceImpl;
import com.app.quantitymeasurement.util.ApplicationConfig;
import com.app.quantitymeasurement.util.ConnectionPool;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class QuantityMeasurementIntegrationTest {

    private ConnectionPool connectionPool;
    private QuantityMeasurementDatabaseRepository repository;
    private QuantityMeasurementServiceImpl service;
    private QuantityMeasurementController controller;

    @BeforeEach
    public void setUp() {
        ApplicationConfig config = ApplicationConfig.getInstance();
        connectionPool = new ConnectionPool(config);
        repository = new QuantityMeasurementDatabaseRepository(connectionPool);
        repository.deleteAll(); // Start fresh
        
        service = new QuantityMeasurementServiceImpl(repository);
        controller = new QuantityMeasurementController(service);
    }

    @AfterEach
    public void tearDown() {
        if (repository != null) {
            repository.deleteAll();
            repository.releaseResources();
        }
    }

    @Test
    public void testCompareIntegration_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");

        QuantityDTO response = controller.performCompare(q1, q2);
        assertTrue(response.getComparisonResult());

        // Verify record persisted in DB
        List<QuantityMeasurementEntity> records = repository.getAllMeasurements();
        assertEquals(1, records.size());
        
        QuantityMeasurementEntity saved = records.get(0);
        assertEquals("COMPARE", saved.getOperationType());
        assertEquals(1.0, saved.getFirstValue());
        assertEquals("FEET", saved.getFirstUnit());
        assertEquals(12.0, saved.getSecondValue());
        assertEquals("INCH", saved.getSecondUnit());
        assertEquals(1.0, saved.getResult(), 1e-6);
        assertFalse(saved.isHasError());
    }

    @Test
    public void testConvertIntegration_Success() {
        QuantityDTO q = new QuantityDTO(2.0, "GALLONS");

        QuantityDTO response = controller.performConvert(q, "LITERS");
        assertEquals(7.57, response.getValue(), 0.01);
        assertEquals("LITERS", response.getUnit());

        // Verify record persisted in DB
        List<QuantityMeasurementEntity> records = repository.getAllMeasurements();
        assertEquals(1, records.size());

        QuantityMeasurementEntity saved = records.get(0);
        assertEquals("CONVERT", saved.getOperationType());
        assertEquals(2.0, saved.getFirstValue());
        assertEquals("GALLONS", saved.getFirstUnit());
        assertEquals(7.57, saved.getResult(), 0.01);
        assertFalse(saved.isHasError());
    }

    @Test
    public void testAddIntegration_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "LITRES");
        QuantityDTO q2 = new QuantityDTO(1000.0, "MILLILITERS");

        QuantityDTO response = controller.performAdd(q1, q2, "LITRES");
        assertEquals(2.0, response.getValue(), 1e-6);

        // Verify record persisted in DB
        List<QuantityMeasurementEntity> records = repository.getAllMeasurements();
        assertEquals(1, records.size());

        QuantityMeasurementEntity saved = records.get(0);
        assertEquals("ADD", saved.getOperationType());
        assertEquals(2.0, saved.getResult(), 1e-6);
        assertFalse(saved.isHasError());
    }

    @Test
    public void testErrorHandlingIntegration_ExceptionPersisted() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(1.0, "CELSIUS"); // Incompatible categories

        assertThrows(RuntimeException.class, () -> controller.performCompare(q1, q2));

        // Verify error details persisted in DB
        List<QuantityMeasurementEntity> records = repository.getAllMeasurements();
        assertEquals(1, records.size());

        QuantityMeasurementEntity saved = records.get(0);
        assertEquals("COMPARE", saved.getOperationType());
        assertTrue(saved.isHasError());
        assertNotNull(saved.getErrorMessage());
        assertTrue(saved.getErrorMessage().contains("Incompatible measurement categories"));
    }
}
