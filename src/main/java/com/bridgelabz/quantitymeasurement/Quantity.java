package com.bridgelabz.quantitymeasurement;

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
        double convertedValue = this.unit.convertToBaseUnit(this.value) / targetUnit.getConversionFactor();
        return new Quantity<>(convertedValue, targetUnit);
    }

    public Quantity<U> add(Quantity<U> other) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double sumInBase = this.unit.convertToBaseUnit(this.value) + other.unit.convertToBaseUnit(other.value);
        double sumInTarget = sumInBase / targetUnit.getConversionFactor();
        return new Quantity<>(sumInTarget, targetUnit);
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
