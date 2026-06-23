package com.bridgelabz.quantitymeasurement;

public enum VolumeUnit implements IMeasurable {
    LITERS(1.0),
    LITRE(1.0),
    MILLILITERS(0.001),
    MILLILITRE(0.001),
    GALLONS(3.78541),
    GALLON(3.78541);

    public final double conversionFactor;

    VolumeUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    @Override
    public double getConversionFactor() {
        return conversionFactor;
    }

    @Override
    public double convertToBaseUnit(double value) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return value * this.conversionFactor;
    }

    @Override
    public double convertFromBaseUnit(double baseValue) {
        if (!Double.isFinite(baseValue)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return baseValue / this.conversionFactor;
    }

    @Override
    public String getUnitName() {
        return this.name();
    }

    @Override
    public String getMeasurementType() {
        return "VOLUME";
    }

    @Override
    public IMeasurable getUnitInstance(String unitName) {
        return fromString(unitName);
    }

    public static VolumeUnit fromString(String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        switch (unitStr.toLowerCase()) {
            case "liter":
            case "liters":
            case "litre":
            case "litres":
            case "l":
                return LITERS;
            case "milliliter":
            case "milliliters":
            case "millilitre":
            case "millilitres":
            case "ml":
                return MILLILITERS;
            case "gallon":
            case "gallons":
            case "gal":
                return GALLONS;
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unitStr);
        }
    }
}
