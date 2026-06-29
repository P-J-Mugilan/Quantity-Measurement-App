package com.bridgelabz.quantitymeasurement;

public class QuantityLength {
    protected final double value;
    protected final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        this.value = value;
        this.unit = unit;
    }

    public QuantityLength(double value, String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        this.value = value;
        this.unit = LengthUnit.fromString(unitStr);
    }

    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    public double getValueInBaseUnit() {
        return this.value * this.unit.getConversionFactor();
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target units cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        double valueInBase = value * source.getConversionFactor();
        return valueInBase / target.getConversionFactor();
    }

    public QuantityLength convertTo(LengthUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        double convertedValue = convert(this.value, this.unit, targetUnit);
        return new QuantityLength(convertedValue, targetUnit);
    }

    public QuantityLength add(QuantityLength other) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return add(this, other, this.unit);
    }

    public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }
        return add(this, other, targetUnit);
    }

    public static QuantityLength add(QuantityLength l1, QuantityLength l2, LengthUnit targetUnit) {
        if (l1 == null || l2 == null || targetUnit == null) {
            throw new IllegalArgumentException("Operands and target unit cannot be null");
        }
        double sum = add(l1.value, l1.unit, l2.value, l2.unit, targetUnit);
        return new QuantityLength(sum, targetUnit);
    }

    public static double add(double v1, LengthUnit u1, double v2, LengthUnit u2, LengthUnit target) {
        if (u1 == null || u2 == null || target == null) {
            throw new IllegalArgumentException("Units cannot be null");
        }
        if (!Double.isFinite(v1) || !Double.isFinite(v2)) {
            throw new IllegalArgumentException("Values must be finite numbers");
        }
        double v1InBase = v1 * u1.getConversionFactor();
        double v2InBase = v2 * u2.getConversionFactor();
        double sumInBase = v1InBase + v2InBase;
        return sumInBase / target.getConversionFactor();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QuantityLength other = (QuantityLength) obj;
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
