package com.app.quantitymeasurement.services;

import com.app.quantitymeasurement.model.*;
import com.app.quantitymeasurement.unit.IMeasurable;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.repository.QuantityMeasurementRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuantityMeasurementServiceImpl implements IQuantityMeasurementService {
    private static final Logger logger = LoggerFactory.getLogger(QuantityMeasurementServiceImpl.class);
    
    private final QuantityMeasurementRepository repository;

    @Autowired
    public QuantityMeasurementServiceImpl(QuantityMeasurementRepository repository) {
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
        if (dto.getValue() == null || !Double.isFinite(dto.getValue())) {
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
    public QuantityMeasurementDTO compare(QuantityDTO q1, QuantityDTO q2) {
        try {
            QuantityModel<IMeasurable> m1 = toModel(q1);
            QuantityModel<IMeasurable> m2 = toModel(q2);

            validateCompatible(m1.getUnit(), m2.getUnit());

            double v1 = m1.getUnit().convertToBaseUnit(m1.getValue());
            double v2 = m2.getUnit().convertToBaseUnit(m2.getValue());
            boolean isEqual = Math.abs(v1 - v2) < 0.01;

            QuantityMeasurementEntity entity = QuantityMeasurementEntity.builder()
                    .operation("COMPARE")
                    .thisValue(q1.getValue())
                    .thisUnit(q1.getUnit())
                    .thisMeasurementType(m1.getUnit().getMeasurementType())
                    .thatValue(q2.getValue())
                    .thatUnit(q2.getUnit())
                    .thatMeasurementType(m2.getUnit().getMeasurementType())
                    .resultValue(isEqual ? 1.0 : 0.0)
                    .resultString(String.valueOf(isEqual))
                    .error(false)
                    .build();

            entity = repository.save(entity);
            return QuantityMeasurementDTO.fromEntity(entity);
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = QuantityMeasurementEntity.builder()
                    .operation("COMPARE")
                    .thisValue(q1 != null ? q1.getValue() : null)
                    .thisUnit(q1 != null ? q1.getUnit() : null)
                    .thisMeasurementType(q1 != null ? q1.getMeasurementType() : null)
                    .thatValue(q2 != null ? q2.getValue() : null)
                    .thatUnit(q2 != null ? q2.getUnit() : null)
                    .thatMeasurementType(q2 != null ? q2.getMeasurementType() : null)
                    .error(true)
                    .errorMessage(ex.getMessage())
                    .build();
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityMeasurementDTO convert(QuantityDTO q, String targetUnitStr) {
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

            QuantityMeasurementEntity entity = QuantityMeasurementEntity.builder()
                    .operation("CONVERT")
                    .thisValue(q.getValue())
                    .thisUnit(q.getUnit())
                    .thisMeasurementType(model.getUnit().getMeasurementType())
                    .resultValue(convertedValue)
                    .resultUnit(targetUnit.getUnitName())
                    .resultMeasurementType(targetUnit.getMeasurementType())
                    .resultString(model.getValue() + " " + model.getUnit().getUnitName() + " = " + convertedValue + " " + targetUnit.getUnitName())
                    .error(false)
                    .build();

            entity = repository.save(entity);
            return QuantityMeasurementDTO.fromEntity(entity);
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = QuantityMeasurementEntity.builder()
                    .operation("CONVERT")
                    .thisValue(q != null ? q.getValue() : null)
                    .thisUnit(q != null ? q.getUnit() : null)
                    .thisMeasurementType(q != null ? q.getMeasurementType() : null)
                    .thatUnit(targetUnitStr)
                    .error(true)
                    .errorMessage(ex.getMessage())
                    .build();
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityMeasurementDTO add(QuantityDTO q1, QuantityDTO q2, String targetUnitStr) {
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

            QuantityMeasurementEntity entity = QuantityMeasurementEntity.builder()
                    .operation("ADD")
                    .thisValue(q1.getValue())
                    .thisUnit(q1.getUnit())
                    .thisMeasurementType(m1.getUnit().getMeasurementType())
                    .thatValue(q2.getValue())
                    .thatUnit(q2.getUnit())
                    .thatMeasurementType(m2.getUnit().getMeasurementType())
                    .resultValue(sumInTarget)
                    .resultUnit(targetUnit.getUnitName())
                    .resultMeasurementType(targetUnit.getMeasurementType())
                    .resultString(q1.getValue() + " " + q1.getUnit() + " + " + q2.getValue() + " " + q2.getUnit() + " = " + sumInTarget + " " + targetUnit.getUnitName())
                    .error(false)
                    .build();

            entity = repository.save(entity);
            return QuantityMeasurementDTO.fromEntity(entity);
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = QuantityMeasurementEntity.builder()
                    .operation("ADD")
                    .thisValue(q1 != null ? q1.getValue() : null)
                    .thisUnit(q1 != null ? q1.getUnit() : null)
                    .thisMeasurementType(q1 != null ? q1.getMeasurementType() : null)
                    .thatValue(q2 != null ? q2.getValue() : null)
                    .thatUnit(q2 != null ? q2.getUnit() : null)
                    .thatMeasurementType(q2 != null ? q2.getMeasurementType() : null)
                    .resultUnit(targetUnitStr)
                    .error(true)
                    .errorMessage(ex.getMessage())
                    .build();
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityMeasurementDTO subtract(QuantityDTO q1, QuantityDTO q2, String targetUnitStr) {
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

            QuantityMeasurementEntity entity = QuantityMeasurementEntity.builder()
                    .operation("SUBTRACT")
                    .thisValue(q1.getValue())
                    .thisUnit(q1.getUnit())
                    .thisMeasurementType(m1.getUnit().getMeasurementType())
                    .thatValue(q2.getValue())
                    .thatUnit(q2.getUnit())
                    .thatMeasurementType(m2.getUnit().getMeasurementType())
                    .resultValue(roundedDiff)
                    .resultUnit(targetUnit.getUnitName())
                    .resultMeasurementType(targetUnit.getMeasurementType())
                    .resultString(q1.getValue() + " " + q1.getUnit() + " - " + q2.getValue() + " " + q2.getUnit() + " = " + roundedDiff + " " + targetUnit.getUnitName())
                    .error(false)
                    .build();

            entity = repository.save(entity);
            return QuantityMeasurementDTO.fromEntity(entity);
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = QuantityMeasurementEntity.builder()
                    .operation("SUBTRACT")
                    .thisValue(q1 != null ? q1.getValue() : null)
                    .thisUnit(q1 != null ? q1.getUnit() : null)
                    .thisMeasurementType(q1 != null ? q1.getMeasurementType() : null)
                    .thatValue(q2 != null ? q2.getValue() : null)
                    .thatUnit(q2 != null ? q2.getUnit() : null)
                    .thatMeasurementType(q2 != null ? q2.getMeasurementType() : null)
                    .resultUnit(targetUnitStr)
                    .error(true)
                    .errorMessage(ex.getMessage())
                    .build();
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public QuantityMeasurementDTO divide(QuantityDTO q1, QuantityDTO q2) {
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

            QuantityMeasurementEntity entity = QuantityMeasurementEntity.builder()
                    .operation("DIVIDE")
                    .thisValue(q1.getValue())
                    .thisUnit(q1.getUnit())
                    .thisMeasurementType(m1.getUnit().getMeasurementType())
                    .thatValue(q2.getValue())
                    .thatUnit(q2.getUnit())
                    .thatMeasurementType(m2.getUnit().getMeasurementType())
                    .resultValue(ratio)
                    .resultUnit("SCALAR")
                    .resultMeasurementType("DIMENSIONLESS")
                    .resultString(q1.getValue() + " " + q1.getUnit() + " / " + q2.getValue() + " " + q2.getUnit() + " = " + ratio)
                    .error(false)
                    .build();

            entity = repository.save(entity);
            return QuantityMeasurementDTO.fromEntity(entity);
        } catch (Exception e) {
            QuantityMeasurementException ex = wrapException(e);
            QuantityMeasurementEntity errorEntity = QuantityMeasurementEntity.builder()
                    .operation("DIVIDE")
                    .thisValue(q1 != null ? q1.getValue() : null)
                    .thisUnit(q1 != null ? q1.getUnit() : null)
                    .thisMeasurementType(q1 != null ? q1.getMeasurementType() : null)
                    .thatValue(q2 != null ? q2.getValue() : null)
                    .thatUnit(q2 != null ? q2.getUnit() : null)
                    .thatMeasurementType(q2 != null ? q2.getMeasurementType() : null)
                    .error(true)
                    .errorMessage(ex.getMessage())
                    .build();
            repository.save(errorEntity);
            throw ex;
        }
    }

    @Override
    public List<QuantityMeasurementDTO> getHistoryByOperation(String operation) {
        List<QuantityMeasurementEntity> entities = repository.findByOperation(operation.toUpperCase());
        return QuantityMeasurementDTO.fromEntityList(entities);
    }

    @Override
    public List<QuantityMeasurementDTO> getHistoryByMeasurementType(String measurementType) {
        List<QuantityMeasurementEntity> entities = repository.findByThisMeasurementType(measurementType.toUpperCase());
        return QuantityMeasurementDTO.fromEntityList(entities);
    }

    @Override
    public long getCountByOperation(String operation) {
        return repository.countByOperationAndErrorFalse(operation.toUpperCase());
    }
}
