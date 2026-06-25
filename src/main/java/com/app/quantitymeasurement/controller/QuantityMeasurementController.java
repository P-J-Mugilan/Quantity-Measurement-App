package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.services.IQuantityMeasurementService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QuantityMeasurementController {
    private static final Logger logger = LoggerFactory.getLogger(QuantityMeasurementController.class);
    private final IQuantityMeasurementService service;

    public QuantityMeasurementController(IQuantityMeasurementService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service cannot be null");
        }
        this.service = service;
    }

    private void validateDTO(QuantityDTO dto) {
        if (dto == null) {
            throw new QuantityMeasurementException("Operand cannot be null");
        }
        if (dto.getUnit() == null || dto.getUnit().trim().isEmpty()) {
            throw new QuantityMeasurementException("Unit cannot be null");
        }
        if (!Double.isFinite(dto.getValue())) {
            throw new QuantityMeasurementException("Value must be a finite number");
        }
    }

    public QuantityDTO performCompare(QuantityDTO q1, QuantityDTO q2) {
        validateDTO(q1);
        validateDTO(q2);
        return service.compare(q1, q2);
    }

    public QuantityDTO performConvert(QuantityDTO q, String targetUnit) {
        validateDTO(q);
        if (targetUnit == null || targetUnit.trim().isEmpty()) {
            throw new QuantityMeasurementException("Target unit cannot be null or empty");
        }
        return service.convert(q, targetUnit);
    }

    public QuantityDTO performAdd(QuantityDTO q1, QuantityDTO q2, String targetUnit) {
        validateDTO(q1);
        validateDTO(q2);
        if (targetUnit == null || targetUnit.trim().isEmpty()) {
            throw new QuantityMeasurementException("Target unit cannot be null or empty");
        }
        return service.add(q1, q2, targetUnit);
    }

    public QuantityDTO performSubtract(QuantityDTO q1, QuantityDTO q2, String targetUnit) {
        validateDTO(q1);
        validateDTO(q2);
        if (targetUnit == null || targetUnit.trim().isEmpty()) {
            throw new QuantityMeasurementException("Target unit cannot be null or empty");
        }
        return service.subtract(q1, q2, targetUnit);
    }

    public QuantityDTO performDivide(QuantityDTO q1, QuantityDTO q2) {
        validateDTO(q1);
        validateDTO(q2);
        return service.divide(q1, q2);
    }
}
