package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.model.QuantityInputDTO;
import com.app.quantitymeasurement.model.QuantityMeasurementDTO;
import com.app.quantitymeasurement.services.IQuantityMeasurementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/quantities")
@Tag(name = "Quantity Measurement API", description = "Endpoints for comparing, converting, and performing arithmetic operations on various quantities")
public class QuantityMeasurementController {
    private static final Logger logger = LoggerFactory.getLogger(QuantityMeasurementController.class);
    
    private final IQuantityMeasurementService service;

    @Autowired
    public QuantityMeasurementController(IQuantityMeasurementService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null");
        }
        this.service = service;
    }

    @PostMapping("/compare")
    @Operation(summary = "Compare two quantities", description = "Compares two compatible quantities to check if they are equal.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comparison completed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid quantities or incompatible units")
    })
    public ResponseEntity<QuantityMeasurementDTO> compare(@Valid @RequestBody QuantityInputDTO input) {
        logger.info("REST request to compare quantities: {} and {}", input.getThisQuantity(), input.getThatQuantity());
        QuantityMeasurementDTO result = service.compare(input.getThisQuantity(), input.getThatQuantity());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/convert")
    @Operation(summary = "Convert quantity to target unit", description = "Converts a given quantity to the specified target unit.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Conversion completed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid quantity or incompatible unit conversion")
    })
    public ResponseEntity<QuantityMeasurementDTO> convert(@Valid @RequestBody QuantityInputDTO input) {
        logger.info("REST request to convert quantity: {} to target unit: {}", input.getThisQuantity(), input.getTargetUnit());
        QuantityMeasurementDTO result = service.convert(input.getThisQuantity(), input.getTargetUnit());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/add")
    @Operation(summary = "Add two quantities", description = "Adds two compatible quantities and converts the sum to a specified target unit.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Addition completed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid quantities or incompatible units")
    })
    public ResponseEntity<QuantityMeasurementDTO> add(@Valid @RequestBody QuantityInputDTO input) {
        logger.info("REST request to add quantities: {} + {}, target: {}", input.getThisQuantity(), input.getThatQuantity(), input.getTargetUnit());
        QuantityMeasurementDTO result = service.add(input.getThisQuantity(), input.getThatQuantity(), input.getTargetUnit());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/subtract")
    @Operation(summary = "Subtract two quantities", description = "Subtracts one quantity from another and converts the result to a specified target unit.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Subtraction completed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid quantities or incompatible units")
    })
    public ResponseEntity<QuantityMeasurementDTO> subtract(@Valid @RequestBody QuantityInputDTO input) {
        logger.info("REST request to subtract quantities: {} - {}, target: {}", input.getThisQuantity(), input.getThatQuantity(), input.getTargetUnit());
        QuantityMeasurementDTO result = service.subtract(input.getThisQuantity(), input.getThatQuantity(), input.getTargetUnit());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/divide")
    @Operation(summary = "Divide two quantities", description = "Divides one quantity by another compatible quantity, returning a dimensionless scalar ratio.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Division completed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid quantities, incompatible units, or division by zero")
    })
    public ResponseEntity<QuantityMeasurementDTO> divide(@Valid @RequestBody QuantityInputDTO input) {
        logger.info("REST request to divide quantities: {} by {}", input.getThisQuantity(), input.getThatQuantity());
        QuantityMeasurementDTO result = service.divide(input.getThisQuantity(), input.getThatQuantity());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/history/operation/{operation}")
    @Operation(summary = "Get execution history by operation type", description = "Retrieves all saved quantity measurement operation records filtered by the operation type.")
    public ResponseEntity<List<QuantityMeasurementDTO>> getHistoryByOperation(@PathVariable String operation) {
        logger.info("REST request to get execution history for operation: {}", operation);
        List<QuantityMeasurementDTO> history = service.getHistoryByOperation(operation);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/history/type/{measurementType}")
    @Operation(summary = "Get execution history by measurement type", description = "Retrieves all saved quantity measurement operation records filtered by the measurement type.")
    public ResponseEntity<List<QuantityMeasurementDTO>> getHistoryByMeasurementType(@PathVariable String measurementType) {
        logger.info("REST request to get execution history for measurement type: {}", measurementType);
        List<QuantityMeasurementDTO> history = service.getHistoryByMeasurementType(measurementType);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/count/{operation}")
    @Operation(summary = "Get success execution count of an operation", description = "Retrieves the count of successfully executed operations of a given type.")
    public ResponseEntity<Long> getCountByOperation(@PathVariable String operation) {
        logger.info("REST request to get success count for operation: {}", operation);
        long count = service.getCountByOperation(operation);
        return ResponseEntity.ok(count);
    }
}
