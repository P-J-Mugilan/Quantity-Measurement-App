package com.app.quantitymeasurement.entity;

import com.app.quantitymeasurement.unit.IMeasurable;
import com.app.quantitymeasurement.unit.LengthUnit;
import com.app.quantitymeasurement.unit.WeightUnit;
import com.app.quantitymeasurement.unit.VolumeUnit;
import com.app.quantitymeasurement.unit.TemperatureUnit;

import java.util.function.DoubleBinaryOperator;

public class Quantity<U extends IMeasurable> {
    protected final double value;
    protected final U unit;

    public Quantity(double value, U unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        this.value = value;
        this.unit = unit;
    }

    @SuppressWarnings("unchecked")
    public Quantity(double value, String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        IMeasurable parsedUnit = null;
        try {
            parsedUnit = LengthUnit.fromString(unitStr);
        } catch (IllegalArgumentException e) {
            // ignore
        }

        if (parsedUnit == null) {
            try {
                parsedUnit = WeightUnit.fromString(unitStr);
            } catch (IllegalArgumentException e) {
                // ignore
            }
        }

        if (parsedUnit == null) {
            try {
                parsedUnit = VolumeUnit.fromString(unitStr);
            } catch (IllegalArgumentException e) {
                // ignore
            }
        }

        if (parsedUnit == null) {
            try {
                parsedUnit = TemperatureUnit.fromString(unitStr);
            } catch (IllegalArgumentException e) {
                // ignore
            }
        }

        if (parsedUnit == null) {
            throw new IllegalArgumentException("Unsupported unit: " + unitStr);
        }

        this.value = value;
        this.unit = (U) parsedUnit;
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    public double getValueInBaseUnit() {
        return this.unit.convertToBaseUnit(this.value);
    }

    public Quantity<U> convertTo(U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double convertedValue;
        if (this.unit.getClass().getSimpleName().equals("TemperatureUnit")) {
            convertedValue = targetUnit.convertFromBaseUnit(this.unit.convertToBaseUnit(this.value));
        } else {
            convertedValue = this.unit.convertToBaseUnit(this.value) / targetUnit.getConversionFactor();
        }
        return new Quantity<>(convertedValue, targetUnit);
    }

    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);
        double sumInBase = performBaseArithmetic(other, ArithmeticOperation.ADD);
        double sumInTarget = sumInBase / targetUnit.getConversionFactor();
        return new Quantity<>(sumInTarget, targetUnit);
    }

    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, this.unit);
    }

    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        validateArithmeticOperands(other, targetUnit, true);
        double diffInBase = performBaseArithmetic(other, ArithmeticOperation.SUBTRACT);
        double diffInTarget = diffInBase / targetUnit.getConversionFactor();
        double roundedDiff = Math.round(diffInTarget * 100.0) / 100.0;
        if (roundedDiff == 0.0 && diffInTarget != 0.0) {
            roundedDiff = diffInTarget;
        }
        return new Quantity<>(roundedDiff, targetUnit);
    }

    public double divide(Quantity<U> other) {
        validateArithmeticOperands(other, null, false);
        return performBaseArithmetic(other, ArithmeticOperation.DIVIDE);
    }

    private enum ArithmeticOperation {
        ADD((left, right) -> left + right),
        SUBTRACT((left, right) -> left - right),
        DIVIDE((left, right) -> {
            if (right == 0.0) {
                throw new ArithmeticException("Division by zero");
            }
            return left / right;
        });

        private final DoubleBinaryOperator operator;

        ArithmeticOperation(DoubleBinaryOperator operator) {
            this.operator = operator;
        }

        public double compute(double left, double right) {
            return operator.applyAsDouble(left, right);
        }
    }

    private void validateArithmeticOperands(Quantity<U> other, U targetUnit, boolean targetUnitRequired) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (targetUnitRequired && targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        if (this.unit.getClass() != other.unit.getClass()) {
            throw new IllegalArgumentException("Incompatible measurement categories");
        }
        if (!Double.isFinite(this.value) || !Double.isFinite(other.value)) {
            throw new IllegalArgumentException("Values must be finite numbers");
        }
    }

    private double performBaseArithmetic(Quantity<U> other, ArithmeticOperation operation) {
        this.unit.validateOperationSupport(operation.name());
        double thisInBase = this.unit.convertToBaseUnit(this.value);
        double otherInBase = other.unit.convertToBaseUnit(other.value);
        return operation.compute(thisInBase, otherInBase);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj instanceof Quantity) {
            Quantity<?> other = (Quantity<?>) obj;
            if (this.unit.getClass() != other.unit.getClass()) {
                return false;
            }
            double diff = Math.abs(this.getValueInBaseUnit() - other.getValueInBaseUnit());
            return diff < 0.01;
        }
        return false;
    }

    @Override
    public int hashCode() {
        double roundedVal = Math.round(getValueInBaseUnit() * 100.0) / 100.0;
        return Double.hashCode(roundedVal);
    }

    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}
