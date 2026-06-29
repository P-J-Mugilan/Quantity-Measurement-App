package com.bridgelabz.quantitymeasurement;

public class QuantityWeight extends Quantity<WeightUnit> {

    public QuantityWeight(double value, WeightUnit unit) {
        super(value, unit);
    }

    public QuantityWeight(double value, String unitStr) {
        super(value, unitStr);
    }

    public static double convert(double value, WeightUnit source, WeightUnit target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target units cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return source.convertToBaseUnit(value) / target.getConversionFactor();
    }

    public QuantityWeight convertTo(WeightUnit targetUnit) {
        Quantity<WeightUnit> res = super.convertTo(targetUnit);
        return new QuantityWeight(res.getValue(), res.getUnit());
    }

    public QuantityWeight add(QuantityWeight other) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        Quantity<WeightUnit> res = super.add(other);
        return new QuantityWeight(res.getValue(), res.getUnit());
    }

    public QuantityWeight add(QuantityWeight other, WeightUnit targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        Quantity<WeightUnit> res = super.add(other, targetUnit);
        return new QuantityWeight(res.getValue(), res.getUnit());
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
        double sumInBase = u1.convertToBaseUnit(v1) + u2.convertToBaseUnit(v2);
        return sumInBase / target.getConversionFactor();
    }
}
