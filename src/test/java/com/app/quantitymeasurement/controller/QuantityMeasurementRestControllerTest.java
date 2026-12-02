package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.exception.QuantityApiException;
import com.app.quantitymeasurement.model.QuantityDTO;
import com.app.quantitymeasurement.model.QuantityMeasurementDTO;
import com.app.quantitymeasurement.service.QuantityMeasurementSpringService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(QuantityMeasurementRestController.class)
class QuantityMeasurementRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private QuantityMeasurementSpringService service;

    @Test
    void testCompareEndpoint() throws Exception {
        QuantityDTO first = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityDTO second = new QuantityDTO(12.0, "INCHES", "LengthUnit");
        QuantityMeasurementDTO response = new QuantityMeasurementDTO(
                1L, "COMPARE", first, second, null, true, null, false, null, LocalDateTime.now());

        when(service.compare(any(), any())).thenReturn(response);

        mockMvc.perform(post("/api/v1/quantities/compare")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "thisQuantityDTO": {"value": 1.0, "unit": "FEET", "measurementType": "LengthUnit"},
                                  "thatQuantityDTO": {"value": 12.0, "unit": "INCHES", "measurementType": "LengthUnit"}
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("COMPARE"))
                .andExpect(jsonPath("$.comparisonResult").value(true));
    }

    @Test
    void testConvertAddSubtractDivideEndpoints() throws Exception {
        QuantityDTO feet = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityDTO inches = new QuantityDTO(12.0, "INCHES", "LengthUnit");
        QuantityDTO result = new QuantityDTO(12.0, "INCHES", "LengthUnit");

        when(service.convert(any(), eq("INCHES"))).thenReturn(
                new QuantityMeasurementDTO(2L, "CONVERT", feet, null, result, null, null, false, null, LocalDateTime.now()));
        when(service.add(any(), any(), any())).thenReturn(
                new QuantityMeasurementDTO(3L, "ADD", feet, inches, new QuantityDTO(2.0, "FEET", "LengthUnit"), null, null, false, null, LocalDateTime.now()));
        when(service.subtract(any(), any(), any())).thenReturn(
                new QuantityMeasurementDTO(4L, "SUBTRACT", feet, inches, new QuantityDTO(0.0, "FEET", "LengthUnit"), null, null, false, null, LocalDateTime.now()));
        when(service.divide(any(), any())).thenReturn(
                new QuantityMeasurementDTO(5L, "DIVIDE", feet, inches, null, null, 1.0, false, null, LocalDateTime.now()));

        mockMvc.perform(post("/api/v1/quantities/convert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "thisQuantityDTO": {"value": 1.0, "unit": "FEET", "measurementType": "LengthUnit"},
                                  "targetUnit": "INCHES"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultQuantityDTO.value").value(12.0));

        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "thisQuantityDTO": {"value": 1.0, "unit": "FEET", "measurementType": "LengthUnit"},
                                  "thatQuantityDTO": {"value": 12.0, "unit": "INCHES", "measurementType": "LengthUnit"},
                                  "targetUnit": "FEET"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultQuantityDTO.value").value(2.0));

        mockMvc.perform(post("/api/v1/quantities/subtract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "thisQuantityDTO": {"value": 1.0, "unit": "FEET", "measurementType": "LengthUnit"},
                                  "thatQuantityDTO": {"value": 12.0, "unit": "INCHES", "measurementType": "LengthUnit"}
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.resultQuantityDTO.value").value(0.0));

        mockMvc.perform(post("/api/v1/quantities/divide")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "thisQuantityDTO": {"value": 1.0, "unit": "FEET", "measurementType": "LengthUnit"},
                                  "thatQuantityDTO": {"value": 12.0, "unit": "INCHES", "measurementType": "LengthUnit"}
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.scalarResult").value(1.0));
    }

    @Test
    void testHistoryCountAndErrorEndpoints() throws Exception {
        QuantityDTO first = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityMeasurementDTO dto = new QuantityMeasurementDTO(
                1L, "COMPARE", first, first, null, true, null, false, null, LocalDateTime.now());

        when(service.getHistory("COMPARE")).thenReturn(List.of(dto));
        when(service.getByType("LengthUnit")).thenReturn(List.of(dto));
        when(service.countSuccessful("COMPARE")).thenReturn(1L);
        when(service.getErrors()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/quantities/history/operation/COMPARE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].operation").value("COMPARE"));

        mockMvc.perform(get("/api/v1/quantities/history/type/LengthUnit"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].operation").value("COMPARE"));

        mockMvc.perform(get("/api/v1/quantities/count/COMPARE"))
                .andExpect(status().isOk())
                .andExpect(content().string("1"));

        mockMvc.perform(get("/api/v1/quantities/history/errored"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void testValidationAndErrorResponses() throws Exception {
        mockMvc.perform(post("/api/v1/quantities/convert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "thisQuantityDTO": {"value": 1.0, "unit": "FEET", "measurementType": "LengthUnit"}
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Target unit is required"));

        when(service.add(any(), any(), any()))
                .thenThrow(new QuantityApiException("ADD Error: Temperature does not support add operation"));

        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "thisQuantityDTO": {"value": 10.0, "unit": "CELSIUS", "measurementType": "TemperatureUnit"},
                                  "thatQuantityDTO": {"value": 20.0, "unit": "CELSIUS", "measurementType": "TemperatureUnit"}
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }
}
