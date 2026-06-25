package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.model.*;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.repository.QuantityMeasurementRepository;
import com.app.quantitymeasurement.services.QuantityMeasurementServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class QuantityMeasurementServiceTest {

    @Mock
    private QuantityMeasurementRepository repository;

    private QuantityMeasurementServiceImpl service;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new QuantityMeasurementServiceImpl(repository);
    }

    @Test
    public void testCompare_EqualQuantities() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        q1.setMeasurementType("LENGTH");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        q2.setMeasurementType("LENGTH");

        // mock save behaviour to return entity with generated id
        when(repository.save(any(QuantityMeasurementEntity.class))).thenAnswer(invocation -> {
            QuantityMeasurementEntity entity = invocation.getArgument(0);
            entity.setId(1L);
            return entity;
        });

        QuantityMeasurementDTO result = service.compare(q1, q2);

        assertNotNull(result);
        assertEquals("true", result.getResultString());
        assertEquals(1.0, result.getResultValue());
        
        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());
        
        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("COMPARE", saved.getOperation());
        assertEquals(1.0, saved.getResultValue());
        assertFalse(saved.isError());
    }

    @Test
    public void testCompare_IncompatibleCategories_ThrowsException() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        q1.setMeasurementType("LENGTH");
        QuantityDTO q2 = new QuantityDTO(1.0, "CELSIUS");
        q2.setMeasurementType("TEMPERATURE");

        assertThrows(QuantityMeasurementException.class, () -> service.compare(q1, q2));

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertTrue(saved.isError());
        assertNotNull(saved.getErrorMessage());
    }

    @Test
    public void testConvert_Success() {
        QuantityDTO q = new QuantityDTO(1.0, "FEET");
        q.setMeasurementType("LENGTH");

        when(repository.save(any(QuantityMeasurementEntity.class))).thenAnswer(invocation -> {
            QuantityMeasurementEntity entity = invocation.getArgument(0);
            entity.setId(2L);
            return entity;
        });

        QuantityMeasurementDTO result = service.convert(q, "INCHES");

        assertNotNull(result);
        assertEquals(12.0, result.getResultValue(), 1e-6);
        assertEquals("INCH", result.getResultUnit());

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("CONVERT", saved.getOperation());
        assertEquals(12.0, saved.getResultValue(), 1e-6);
    }

    @Test
    public void testAdd_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        q1.setMeasurementType("LENGTH");
        QuantityDTO q2 = new QuantityDTO(2.0, "INCHES");
        q2.setMeasurementType("LENGTH");

        when(repository.save(any(QuantityMeasurementEntity.class))).thenAnswer(invocation -> {
            QuantityMeasurementEntity entity = invocation.getArgument(0);
            entity.setId(3L);
            return entity;
        });

        QuantityMeasurementDTO result = service.add(q1, q2, "INCHES");

        assertNotNull(result);
        assertEquals(14.0, result.getResultValue(), 1e-6);

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("ADD", saved.getOperation());
        assertEquals(14.0, saved.getResultValue(), 1e-6);
    }

    @Test
    public void testSubtract_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        q1.setMeasurementType("LENGTH");
        QuantityDTO q2 = new QuantityDTO(2.0, "INCHES");
        q2.setMeasurementType("LENGTH");

        when(repository.save(any(QuantityMeasurementEntity.class))).thenAnswer(invocation -> {
            QuantityMeasurementEntity entity = invocation.getArgument(0);
            entity.setId(4L);
            return entity;
        });

        QuantityMeasurementDTO result = service.subtract(q1, q2, "INCHES");

        assertNotNull(result);
        assertEquals(10.0, result.getResultValue(), 1e-6);

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("SUBTRACT", saved.getOperation());
        assertEquals(10.0, saved.getResultValue(), 1e-6);
    }

    @Test
    public void testDivide_Success() {
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        q1.setMeasurementType("LENGTH");
        QuantityDTO q2 = new QuantityDTO(2.0, "FEET");
        q2.setMeasurementType("LENGTH");

        when(repository.save(any(QuantityMeasurementEntity.class))).thenAnswer(invocation -> {
            QuantityMeasurementEntity entity = invocation.getArgument(0);
            entity.setId(5L);
            return entity;
        });

        QuantityMeasurementDTO result = service.divide(q1, q2);

        assertNotNull(result);
        assertEquals(5.0, result.getResultValue(), 1e-6);

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertEquals("DIVIDE", saved.getOperation());
        assertEquals(5.0, saved.getResultValue(), 1e-6);
    }

    @Test
    public void testDivideByZero_ThrowsException() {
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        q1.setMeasurementType("LENGTH");
        QuantityDTO q2 = new QuantityDTO(0.0, "FEET");
        q2.setMeasurementType("LENGTH");

        assertThrows(QuantityMeasurementException.class, () -> service.divide(q1, q2));

        ArgumentCaptor<QuantityMeasurementEntity> captor = ArgumentCaptor.forClass(QuantityMeasurementEntity.class);
        verify(repository, times(1)).save(captor.capture());

        QuantityMeasurementEntity saved = captor.getValue();
        assertTrue(saved.isError());
    }

    @Test
    public void testGetHistoryByOperation() {
        QuantityMeasurementEntity entity = QuantityMeasurementEntity.builder()
                .id(101L)
                .operation("COMPARE")
                .thisValue(1.0)
                .thisUnit("FEET")
                .error(false)
                .build();
        when(repository.findByOperation("COMPARE")).thenReturn(Arrays.asList(entity));

        List<QuantityMeasurementDTO> history = service.getHistoryByOperation("COMPARE");

        assertNotNull(history);
        assertEquals(1, history.size());
        assertEquals("COMPARE", history.get(0).getOperation());
        verify(repository, times(1)).findByOperation("COMPARE");
    }

    @Test
    public void testGetHistoryByMeasurementType() {
        QuantityMeasurementEntity entity = QuantityMeasurementEntity.builder()
                .id(102L)
                .operation("ADD")
                .thisValue(1.0)
                .thisUnit("FEET")
                .thisMeasurementType("LENGTH")
                .error(false)
                .build();
        when(repository.findByThisMeasurementType("LENGTH")).thenReturn(Arrays.asList(entity));

        List<QuantityMeasurementDTO> history = service.getHistoryByMeasurementType("LENGTH");

        assertNotNull(history);
        assertEquals(1, history.size());
        assertEquals("LENGTH", history.get(0).getThisMeasurementType());
        verify(repository, times(1)).findByThisMeasurementType("LENGTH");
    }

    @Test
    public void testGetCountByOperation() {
        when(repository.countByOperationAndErrorFalse("ADD")).thenReturn(5L);

        long count = service.getCountByOperation("ADD");

        assertEquals(5L, count);
        verify(repository, times(1)).countByOperationAndErrorFalse("ADD");
    }
}
