package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.config.SecurityConfig;
import com.app.quantitymeasurement.model.*;
import com.app.quantitymeasurement.services.IQuantityMeasurementService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(QuantityMeasurementController.class)
@Import(SecurityConfig.class)
public class QuantityMeasurementControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IQuantityMeasurementService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCompare_Success() throws Exception {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET", "LENGTH", false);
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES", "LENGTH", false);
        QuantityInputDTO input = new QuantityInputDTO(q1, q2, null);

        QuantityMeasurementDTO responseDTO = QuantityMeasurementDTO.builder()
                .id(1L)
                .operation("COMPARE")
                .thisValue(1.0)
                .thisUnit("FEET")
                .thatValue(12.0)
                .thatUnit("INCHES")
                .resultValue(1.0)
                .resultString("true")
                .error(false)
                .build();

        when(service.compare(any(QuantityDTO.class), any(QuantityDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/quantities/compare")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultString").value("true"))
                .andExpect(jsonPath("$.thisValue").value(1.0))
                .andExpect(jsonPath("$.thatValue").value(12.0));

        verify(service, times(1)).compare(any(QuantityDTO.class), any(QuantityDTO.class));
    }

    @Test
    public void testCompare_ValidationError_NullValue() throws Exception {
        QuantityDTO q1 = new QuantityDTO(null, "FEET", "LENGTH", false);
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES", "LENGTH", false);
        QuantityInputDTO input = new QuantityInputDTO(q1, q2, null);

        mockMvc.perform(post("/api/v1/quantities/compare")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Error"))
                .andExpect(jsonPath("$.errors['thisQuantity.value']").exists());

        verify(service, never()).compare(any(QuantityDTO.class), any(QuantityDTO.class));
    }

    @Test
    public void testCompare_ValidationError_IncompatibleUnitType() throws Exception {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET", "WEIGHT", false);
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES", "LENGTH", false);
        QuantityInputDTO input = new QuantityInputDTO(q1, q2, null);

        mockMvc.perform(post("/api/v1/quantities/compare")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors['thisQuantity.unitCompatible']").value("Unit is not compatible with the measurement type"));

        verify(service, never()).compare(any(QuantityDTO.class), any(QuantityDTO.class));
    }

    @Test
    public void testConvert_Success() throws Exception {
        QuantityDTO q = new QuantityDTO(1.0, "FEET", "LENGTH", false);
        QuantityInputDTO input = new QuantityInputDTO(q, null, "INCHES");

        QuantityMeasurementDTO responseDTO = QuantityMeasurementDTO.builder()
                .id(2L)
                .operation("CONVERT")
                .thisValue(1.0)
                .thisUnit("FEET")
                .resultValue(12.0)
                .resultUnit("INCHES")
                .resultString("1.0 FEET = 12.0 INCHES")
                .error(false)
                .build();

        when(service.convert(any(QuantityDTO.class), eq("INCHES"))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/quantities/convert")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultValue").value(12.0))
                .andExpect(jsonPath("$.resultUnit").value("INCHES"));

        verify(service, times(1)).convert(any(QuantityDTO.class), eq("INCHES"));
    }

    @Test
    public void testAdd_Success() throws Exception {
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET", "LENGTH", false);
        QuantityDTO q2 = new QuantityDTO(2.0, "INCHES", "LENGTH", false);
        QuantityInputDTO input = new QuantityInputDTO(q1, q2, "INCHES");

        QuantityMeasurementDTO responseDTO = QuantityMeasurementDTO.builder()
                .id(3L)
                .operation("ADD")
                .thisValue(1.0)
                .thisUnit("FEET")
                .thatValue(2.0)
                .thatUnit("INCHES")
                .resultValue(14.0)
                .resultUnit("INCHES")
                .error(false)
                .build();

        when(service.add(any(QuantityDTO.class), any(QuantityDTO.class), eq("INCHES"))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/quantities/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultValue").value(14.0));

        verify(service, times(1)).add(any(QuantityDTO.class), any(QuantityDTO.class), eq("INCHES"));
    }

    @Test
    public void testGetHistoryByOperation() throws Exception {
        QuantityMeasurementDTO record = QuantityMeasurementDTO.builder()
                .id(10L)
                .operation("COMPARE")
                .thisValue(1.0)
                .thisUnit("FEET")
                .error(false)
                .build();

        when(service.getHistoryByOperation("COMPARE")).thenReturn(Arrays.asList(record));

        mockMvc.perform(get("/api/v1/quantities/history/operation/COMPARE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(10))
                .andExpect(jsonPath("$[0].operation").value("COMPARE"));

        verify(service, times(1)).getHistoryByOperation("COMPARE");
    }

    @Test
    public void testGetHistoryByMeasurementType() throws Exception {
        QuantityMeasurementDTO record = QuantityMeasurementDTO.builder()
                .id(11L)
                .operation("CONVERT")
                .thisValue(2.0)
                .thisUnit("KILOGRAM")
                .thisMeasurementType("WEIGHT")
                .error(false)
                .build();

        when(service.getHistoryByMeasurementType("WEIGHT")).thenReturn(Arrays.asList(record));

        mockMvc.perform(get("/api/v1/quantities/history/type/WEIGHT"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(11))
                .andExpect(jsonPath("$[0].thisMeasurementType").value("WEIGHT"));

        verify(service, times(1)).getHistoryByMeasurementType("WEIGHT");
    }

    @Test
    public void testGetCountByOperation() throws Exception {
        when(service.getCountByOperation("ADD")).thenReturn(5L);

        mockMvc.perform(get("/api/v1/quantities/count/ADD"))
                .andExpect(status().isOk())
                .andExpect(content().string("5"));

        verify(service, times(1)).getCountByOperation("ADD");
    }
}
