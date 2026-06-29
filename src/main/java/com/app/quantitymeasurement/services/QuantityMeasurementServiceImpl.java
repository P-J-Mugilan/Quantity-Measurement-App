package com.app.quantitymeasurement.services;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.entity.QuantityModel;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.unit.IMeasurable;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.repository.IQuantityMeasurementRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QuantityMeasurementServiceImpl implements IQuantityMeasurementService {
    private static final Logger logger = LoggerFactory.getLogger(QuantityMeasurementServiceImpl.class);
    private final IQuantityMeasurementRepository repository;

    public QuantityMeasurementServiceImpl(IQuantityMeasurementRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository cannot be null");
        }
        this.repository = repository;
    }

    private QuantityModel<IMeasurable> toModel(QuantityDTO dto) {
        if (dto == null) {
            throw new QuantityMeasurementException("Operand cannot be null");
        }
        if (dto.getUnit() == null) {
            throw new QuantityMeasurementException("Unit cannot be null");
        }
        if (!Double.isFinite(dto.getValue())) {
            throw new QuantityMeasurementException("Value must be a finite number");
        }
        try {
            IMeasurable unit = IMeasurable.getUnitInstanceByName(dto.getUnit());
            return new QuantityModel<>(dto.getValue(), unit);
        } catch (IllegalArgumentException e) {
            throw new QuantityMeasurementException(e.getMessage(), e);
        }
    }

    private void validateCompatible(IMeasurable u1, IMeasurable u2) {
        if (u1 == null || u2 == null) {
            throw new QuantityMeasurementException("Unit cannot be null");
        }
        if (!u1.getMeasurementType().equals(u2.getMeasurementType())) {
            throw new QuantityMeasurementException("Incompatible measurement categories");
        }
    }

    private QuantityMeasurementException wrapException(Exception e) {
        if (e instanceof QuantityMeasurementException) {
            return (QuantityMeasurementException) e;
        }
        return new QuantityMeasurementException(e.getMessage(), e);
    }

    @Override
    public QuantityDTO compare(QuantityDTO q1, QuantityDTO q2) {
        try {
            QuantityModel<IMeasurable> m1 = toModel(q1);
            QuantityModel<IMeasurable> m2 = toModel(q2);

            validateCompatible(m1.getUnit(), m2.getUnit());

            double v1 = m1.getUnit().convertToBaseUnit(m1.getValue());
            double v2 = m2.getUnit().convertToBaseUnit(m2.getValue());
            boolean isEqual = Math.abs(v1 - v2) < 0.01;

            QuantityMeasurementEntity entity = new QuantityMeasurementEntity("COMPARE", m1, m2, isEqual ? 1.0 : 0.0);
            repository.save(entity);

            QuantityDTO result = new QuantityDTO();
            result.setComparisonResult(isEqual);
            return result;
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = new QuantityMeasurementEntity("COMPARE", q1, q2, ex.getMessage());
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityDTO convert(QuantityDTO q, String targetUnitStr) {
        try {
            QuantityModel<IMeasurable> model = toModel(q);
            if (targetUnitStr == null || targetUnitStr.trim().isEmpty()) {
                throw new QuantityMeasurementException("Target unit cannot be null or empty");
            }
            IMeasurable targetUnit = IMeasurable.getUnitInstanceByName(targetUnitStr);

            validateCompatible(model.getUnit(), targetUnit);

            double convertedValue;
            if (model.getUnit().getMeasurementType().equals("TEMPERATURE")) {
                convertedValue = targetUnit.convertFromBaseUnit(model.getUnit().convertToBaseUnit(model.getValue()));
            } else {
                convertedValue = model.getUnit().convertToBaseUnit(model.getValue()) / targetUnit.getConversionFactor();
            }

            QuantityMeasurementEntity entity = new QuantityMeasurementEntity("CONVERT", model, targetUnit, convertedValue);
            repository.save(entity);

            QuantityDTO result = new QuantityDTO();
            result.setValue(convertedValue);
            result.setUnit(targetUnit.getUnitName());
            result.setMeasurementType(targetUnit.getMeasurementType());
            return result;
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = new QuantityMeasurementEntity("CONVERT", q, targetUnitStr, ex.getMessage());
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityDTO add(QuantityDTO q1, QuantityDTO q2, String targetUnitStr) {
        try {
            QuantityModel<IMeasurable> m1 = toModel(q1);
            QuantityModel<IMeasurable> m2 = toModel(q2);
            if (targetUnitStr == null || targetUnitStr.trim().isEmpty()) {
                throw new QuantityMeasurementException("Target unit cannot be null or empty");
            }
            IMeasurable targetUnit = IMeasurable.getUnitInstanceByName(targetUnitStr);

            validateCompatible(m1.getUnit(), m2.getUnit());
            validateCompatible(m1.getUnit(), targetUnit);

            m1.getUnit().validateOperationSupport("ADD");

            double val1InBase = m1.getUnit().convertToBaseUnit(m1.getValue());
            double val2InBase = m2.getUnit().convertToBaseUnit(m2.getValue());
            double sumInBase = val1InBase + val2InBase;
            double sumInTarget = sumInBase / targetUnit.getConversionFactor();

            QuantityMeasurementEntity entity = new QuantityMeasurementEntity("ADD", m1, m2, targetUnit, sumInTarget);
            repository.save(entity);

            QuantityDTO result = new QuantityDTO();
            result.setValue(sumInTarget);
            result.setUnit(targetUnit.getUnitName());
            result.setMeasurementType(targetUnit.getMeasurementType());
            return result;
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = new QuantityMeasurementEntity("ADD", q1, q2, targetUnitStr, ex.getMessage());
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityDTO subtract(QuantityDTO q1, QuantityDTO q2, String targetUnitStr) {
        try {
            QuantityModel<IMeasurable> m1 = toModel(q1);
            QuantityModel<IMeasurable> m2 = toModel(q2);
            if (targetUnitStr == null || targetUnitStr.trim().isEmpty()) {
                throw new QuantityMeasurementException("Target unit cannot be null or empty");
            }
            IMeasurable targetUnit = IMeasurable.getUnitInstanceByName(targetUnitStr);

            validateCompatible(m1.getUnit(), m2.getUnit());
            validateCompatible(m1.getUnit(), targetUnit);

            m1.getUnit().validateOperationSupport("SUBTRACT");

            double val1InBase = m1.getUnit().convertToBaseUnit(m1.getValue());
            double val2InBase = m2.getUnit().convertToBaseUnit(m2.getValue());
            double diffInBase = val1InBase - val2InBase;
            double diffInTarget = diffInBase / targetUnit.getConversionFactor();

            double roundedDiff = Math.round(diffInTarget * 100.0) / 100.0;
            if (roundedDiff == 0.0 && diffInTarget != 0.0) {
                roundedDiff = diffInTarget;
            }

            QuantityMeasurementEntity entity = new QuantityMeasurementEntity("SUBTRACT", m1, m2, targetUnit, roundedDiff);
            repository.save(entity);

            QuantityDTO result = new QuantityDTO();
            result.setValue(roundedDiff);
            result.setUnit(targetUnit.getUnitName());
            result.setMeasurementType(targetUnit.getMeasurementType());
            return result;
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = new QuantityMeasurementEntity("SUBTRACT", q1, q2, targetUnitStr, ex.getMessage());
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityDTO divide(QuantityDTO q1, QuantityDTO q2) {
        try {
            QuantityModel<IMeasurable> m1 = toModel(q1);
            QuantityModel<IMeasurable> m2 = toModel(q2);

            validateCompatible(m1.getUnit(), m2.getUnit());

            m1.getUnit().validateOperationSupport("DIVIDE");

            if (m2.getValue() == 0.0) {
                throw new ArithmeticException("Division by zero");
            }

            double val1InBase = m1.getUnit().convertToBaseUnit(m1.getValue());
            double val2InBase = m2.getUnit().convertToBaseUnit(m2.getValue());
            double ratio = val1InBase / val2InBase;

            QuantityMeasurementEntity entity = new QuantityMeasurementEntity("DIVIDE", m1, m2, ratio);
            repository.save(entity);

            QuantityDTO result = new QuantityDTO();
            result.setValue(ratio);
            result.setUnit("SCALAR");
            result.setMeasurementType("DIMENSIONLESS");
            return result;
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = new QuantityMeasurementEntity("DIVIDE", q1, q2, ex.getMessage());
            repository.save(errorEntity);
            throw ex;
        }
    }
}
