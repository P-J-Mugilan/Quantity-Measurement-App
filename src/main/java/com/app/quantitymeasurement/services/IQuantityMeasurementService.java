package com.app.quantitymeasurement.services;

import com.app.quantitymeasurement.model.QuantityDTO;
import com.app.quantitymeasurement.model.QuantityMeasurementDTO;

import java.util.List;

public interface IQuantityMeasurementService {
    QuantityMeasurementDTO compare(QuantityDTO q1, QuantityDTO q2);
    QuantityMeasurementDTO convert(QuantityDTO q, String targetUnit);
    QuantityMeasurementDTO add(QuantityDTO q1, QuantityDTO q2, String targetUnit);
    QuantityMeasurementDTO subtract(QuantityDTO q1, QuantityDTO q2, String targetUnit);
    QuantityMeasurementDTO divide(QuantityDTO q1, QuantityDTO q2);
    
    List<QuantityMeasurementDTO> getHistoryByOperation(String operation);
    List<QuantityMeasurementDTO> getHistoryByMeasurementType(String measurementType);
    long getCountByOperation(String operation);
}
