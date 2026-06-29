package com.app.quantitymeasurement.entity;

import com.app.quantitymeasurement.unit.LengthUnit;

public class QuantityLength extends Quantity<LengthUnit> {

    public QuantityLength(double value, LengthUnit unit) {
        super(value, unit);
    }

    public static double convert(double value, LengthUnit fromUnit, LengthUnit toUnit) {
        if (fromUnit == null || toUnit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return fromUnit.convertToBaseUnit(value) / toUnit.getConversionFactor();
    }

    public static double add(double val1, LengthUnit u1, double val2, LengthUnit u2, LengthUnit targetUnit) {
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
    public QuantityLength add(Quantity<LengthUnit> other) {
        Quantity<LengthUnit> res = super.add(other);
        return new QuantityLength(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityLength add(Quantity<LengthUnit> other, LengthUnit targetUnit) {
        Quantity<LengthUnit> res = super.add(other, targetUnit);
        return new QuantityLength(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityLength convertTo(LengthUnit targetUnit) {
        Quantity<LengthUnit> res = super.convertTo(targetUnit);
        return new QuantityLength(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityLength subtract(Quantity<LengthUnit> other) {
        Quantity<LengthUnit> res = super.subtract(other);
        return new QuantityLength(res.getValue(), res.getUnit());
    }

    @Override
    public QuantityLength subtract(Quantity<LengthUnit> other, LengthUnit targetUnit) {
        Quantity<LengthUnit> res = super.subtract(other, targetUnit);
        return new QuantityLength(res.getValue(), res.getUnit());
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
