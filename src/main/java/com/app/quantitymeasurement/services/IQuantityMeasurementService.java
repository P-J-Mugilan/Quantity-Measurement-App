package com.app.quantitymeasurement.services;

import com.app.quantitymeasurement.entity.QuantityDTO;

public interface IQuantityMeasurementService {
    QuantityDTO compare(QuantityDTO q1, QuantityDTO q2);
    QuantityDTO convert(QuantityDTO q, String targetUnit);
    QuantityDTO add(QuantityDTO q1, QuantityDTO q2, String targetUnit);
    QuantityDTO subtract(QuantityDTO q1, QuantityDTO q2, String targetUnit);
    QuantityDTO divide(QuantityDTO q1, QuantityDTO q2);
}
