package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.app.quantitymeasurement.services.QuantityMeasurementServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class QuantityMeasurementServiceTest {

    @Mock
    private IQuantityMeasurementRepository repository;

    private QuantityMeasurementServiceImpl service;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new QuantityMeasurementServiceImpl(repository);
    }

    @Test
    public void testCompare_EqualQuantities() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");

        QuantityDTO result = service.compare(q1, q2);

        assertTrue(result.getComparisonResult());
        
        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());
        
        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("COMPARE", saved.getOperationType());
        assertEquals(1.0, saved.getResult());
        assertFalse(saved.isHasError());
    }

    @Test
    public void testCompare_IncompatibleCategories_ThrowsException() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(1.0, "CELSIUS");

        assertThrows(QuantityMeasurementException.class, () -> service.compare(q1, q2));

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertTrue(saved.isHasError());
        assertNotNull(saved.getErrorMessage());
    }

    @Test
    public void testConvert_Success() {
        QuantityDTO q = new QuantityDTO(1.0, "FEET");

        QuantityDTO result = service.convert(q, "INCHES");

        assertEquals(12.0, result.getValue(), 1e-6);
        assertEquals("INCH", result.getUnit());

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("CONVERT", saved.getOperationType());
        assertEquals(12.0, saved.getResult(), 1e-6);
    }

    @Test
    public void testAdd_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(2.0, "INCHES");

        QuantityDTO result = service.add(q1, q2, "INCHES");

        assertEquals(14.0, result.getValue(), 1e-6);

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("ADD", saved.getOperationType());
        assertEquals(14.0, saved.getResult(), 1e-6);
    }

    @Test
    public void testSubtract_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(2.0, "INCHES");

        QuantityDTO result = service.subtract(q1, q2, "INCHES");

        assertEquals(10.0, result.getValue(), 1e-6);

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("SUBTRACT", saved.getOperationType());
        assertEquals(10.0, saved.getResult(), 1e-6);
    }

    @Test
    public void testDivide_Success() {
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(2.0, "FEET");

        QuantityDTO result = service.divide(q1, q2);

        assertEquals(5.0, result.getValue(), 1e-6);

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("DIVIDE", saved.getOperationType());
        assertEquals(5.0, saved.getResult(), 1e-6);
    }

    @Test
    public void testDivideByZero_ThrowsException() {
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(0.0, "FEET");

        assertThrows(QuantityMeasurementException.class, () -> service.divide(q1, q2));

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertTrue(saved.isHasError());
    }
}
