package com.app.quantitymeasurement.entity;

import com.app.quantitymeasurement.unit.WeightUnit;

public class QuantityWeight extends Quantity<WeightUnit> {

    public QuantityWeight(double value, WeightUnit unit) {
        super(value, unit);
    }

    public static double convert(double value, WeightUnit fromUnit, WeightUnit toUnit) {
        if (fromUnit == null || toUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return fromUnit.convertToBaseUnit(value) / toUnit.getConversionFactor();
    }

    public static double add(double val1, WeightUnit u1, double val2, WeightUnit u2, WeightUnit targetUnit) {
        if (u1 == null || u2 == null || targetUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(val1) || !Double.isFinite(val2)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        double sumInBase = u1.convertToBaseUnit(val1) + u2.convertToBaseUnit(val2);
        return sumInBase / targetUnit.getConversionFactor();
    }

    @Override
    public QuantityWeight add(Quantity<WeightUnit> other) {
        Quantity<WeightUnit> res = super.add(other);
        return new QuantityWeight(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityWeight add(Quantity<WeightUnit> other, WeightUnit targetUnit) {
        Quantity<WeightUnit> res = super.add(other, targetUnit);
        return new QuantityWeight(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityWeight convertTo(WeightUnit targetUnit) {
        Quantity<WeightUnit> res = super.convertTo(targetUnit);
        return new QuantityWeight(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityWeight subtract(Quantity<WeightUnit> other) {
        Quantity<WeightUnit> res = super.subtract(other);
        return new QuantityWeight(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityWeight subtract(Quantity<WeightUnit> other, WeightUnit targetUnit) {
        Quantity<WeightUnit> res = super.subtract(other, targetUnit);
        return new QuantityWeight(res.getValue(), res.getUnit());
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
