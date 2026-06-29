package com.bridgelabz.quantitymeasurement;

public class QuantityLength extends Quantity<LengthUnit> {

    public QuantityLength(double value, LengthUnit unit) {
        super(value, unit);
    }

    public QuantityLength(double value, String unitStr) {
        super(value, unitStr);
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target units cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return source.convertToBaseUnit(value) / target.getConversionFactor();
    }

    public QuantityLength convertTo(LengthUnit targetUnit) {
        Quantity<LengthUnit> res = super.convertTo(targetUnit);
        return new QuantityLength(res.getValue(), res.getUnit());
    }

    public QuantityLength add(QuantityLength other) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        Quantity<LengthUnit> res = super.add(other);
        return new QuantityLength(res.getValue(), res.getUnit());
    }

    public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        Quantity<LengthUnit> res = super.add(other, targetUnit);
        return new QuantityLength(res.getValue(), res.getUnit());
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
        double sumInBase = u1.convertToBaseUnit(v1) + u2.convertToBaseUnit(v2);
        return sumInBase / target.getConversionFactor();
    }
}
