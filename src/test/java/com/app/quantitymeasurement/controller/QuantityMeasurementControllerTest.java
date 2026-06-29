package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.services.IQuantityMeasurementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class QuantityMeasurementControllerTest {

    @Mock
    private IQuantityMeasurementService service;

    private QuantityMeasurementController controller;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new QuantityMeasurementController(service);
    }

    @Test
    public void testPerformCompare_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        QuantityDTO expectedResult = new QuantityDTO();
        expectedResult.setComparisonResult(true);

        when(service.compare(q1, q2)).thenReturn(expectedResult);

        QuantityDTO result = controller.performCompare(q1, q2);

        assertNotNull(result);
        assertTrue(result.getComparisonResult());
        verify(service, times(1)).compare(q1, q2);
    }

    @Test
    public void testPerformCompare_NullOperand_ThrowsException() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        assertThrows(QuantityMeasurementException.class, () -> controller.performCompare(q1, null));
        assertThrows(QuantityMeasurementException.class, () -> controller.performCompare(null, q1));
    }

    @Test
    public void testPerformCompare_NullUnit_ThrowsException() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, (String) null);
        assertThrows(QuantityMeasurementException.class, () -> controller.performCompare(q1, q2));
    }

    @Test
    public void testPerformCompare_InfiniteValue_ThrowsException() {
        QuantityDTO q1 = new QuantityDTO(Double.POSITIVE_INFINITY, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        assertThrows(QuantityMeasurementException.class, () -> controller.performCompare(q1, q2));
    }

    @Test
    public void testPerformConvert_Success() {
        QuantityDTO q = new QuantityDTO(1.0, "FEET");
        QuantityDTO expectedResult = new QuantityDTO(12.0, "INCH");

        when(service.convert(q, "INCHES")).thenReturn(expectedResult);

        QuantityDTO result = controller.performConvert(q, "INCHES");

        assertNotNull(result);
        assertEquals(12.0, result.getValue(), 1e-6);
        assertEquals("INCH", result.getUnit());
        verify(service, times(1)).convert(q, "INCHES");
    }

    @Test
    public void testPerformConvert_NullTargetUnit_ThrowsException() {
        QuantityDTO q = new QuantityDTO(1.0, "FEET");
        assertThrows(QuantityMeasurementException.class, () -> controller.performConvert(q, null));
        assertThrows(QuantityMeasurementException.class, () -> controller.performConvert(q, "   "));
    }

    @Test
    public void testPerformAdd_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(2.0, "INCH");
        QuantityDTO expectedResult = new QuantityDTO(14.0, "INCH");

        when(service.add(q1, q2, "INCH")).thenReturn(expectedResult);

        QuantityDTO result = controller.performAdd(q1, q2, "INCH");

        assertNotNull(result);
        assertEquals(14.0, result.getValue(), 1e-6);
        verify(service, times(1)).add(q1, q2, "INCH");
    }

    @Test
    public void testPerformSubtract_Success() {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(2.0, "INCH");
        QuantityDTO expectedResult = new QuantityDTO(10.0, "INCH");

        when(service.subtract(q1, q2, "INCH")).thenReturn(expectedResult);

        QuantityDTO result = controller.performSubtract(q1, q2, "INCH");

        assertNotNull(result);
        assertEquals(10.0, result.getValue(), 1e-6);
        verify(service, times(1)).subtract(q1, q2, "INCH");
    }

    @Test
    public void testPerformDivide_Success() {
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(2.0, "FEET");
        QuantityDTO expectedResult = new QuantityDTO(5.0, "SCALAR");

        when(service.divide(q1, q2)).thenReturn(expectedResult);

        QuantityDTO result = controller.performDivide(q1, q2);

        assertNotNull(result);
        assertEquals(5.0, result.getValue(), 1e-6);
        verify(service, times(1)).divide(q1, q2);
    }
}
