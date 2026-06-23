package com.bridgelabz.quantitymeasurement;

public class QuantityWeight {
    protected final double value;
    protected final WeightUnit unit;

    public QuantityWeight(double value, WeightUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        this.value = value;
        this.unit = unit;
    }

    public QuantityWeight(double value, String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        this.value = value;
        this.unit = WeightUnit.fromString(unitStr);
    }

    public double getValue() {
        return value;
    }

    public WeightUnit getUnit() {
        return unit;
    }

    public double getValueInBaseUnit() {
        return this.unit.convertToBaseUnit(this.value);
    }

    public static double convert(double value, WeightUnit source, WeightUnit target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target units cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        double valueInBase = source.convertToBaseUnit(value);
        return target.convertFromBaseUnit(valueInBase);
    }

    public QuantityWeight convertTo(WeightUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double convertedValue = convert(this.value, this.unit, targetUnit);
        return new QuantityWeight(convertedValue, targetUnit);
    }

    public QuantityWeight add(QuantityWeight other) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return add(this, other, this.unit);
    }

    public QuantityWeight add(QuantityWeight other, WeightUnit targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        return add(this, other, targetUnit);
    }

    public static QuantityWeight add(QuantityWeight w1, QuantityWeight w2, WeightUnit targetUnit) {
        if (w1 == null || w2 == null || targetUnit == null) {
            throw new IllegalArgumentException("Operands and target unit cannot be null");
        }
        double sum = add(w1.value, w1.unit, w2.value, w2.unit, targetUnit);
        return new QuantityWeight(sum, targetUnit);
    }

    public static double add(double v1, WeightUnit u1, double v2, WeightUnit u2, WeightUnit target) {
        if (u1 == null || u2 == null || target == null) {
            throw new IllegalArgumentException("Units cannot be null");
        }
        if (!Double.isFinite(v1) || !Double.isFinite(v2)) {
            throw new IllegalArgumentException("Values must be finite numbers");
        }
        double v1InBase = u1.convertToBaseUnit(v1);
        double v2InBase = u2.convertToBaseUnit(v2);
        double sumInBase = v1InBase + v2InBase;
        return target.convertFromBaseUnit(sumInBase);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QuantityWeight other = (QuantityWeight) obj;
        double diff = Math.abs(this.getValueInBaseUnit() - other.getValueInBaseUnit());
        return diff < 0.01;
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
