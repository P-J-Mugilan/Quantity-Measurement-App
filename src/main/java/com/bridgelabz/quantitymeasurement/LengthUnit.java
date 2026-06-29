package com.bridgelabz.quantitymeasurement;

public enum LengthUnit implements IMeasurable {
    FEET(1.0),
    INCH(1.0 / 12.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(0.393701 / 12.0);

    public final double conversionFactor;

    LengthUnit(double conversionFactor) {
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
        return "LENGTH";
    }

    @Override
    public IMeasurable getUnitInstance(String unitName) {
        return fromString(unitName);
    }

    public static LengthUnit fromString(String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        switch (unitStr.toLowerCase()) {
            case "feet":
            case "foot":
                return FEET;
            case "inch":
            case "inches":
                return INCH;
            case "yard":
            case "yards":
            case "yd":
                return YARDS;
            case "centimeter":
            case "centimeters":
            case "cm":
                return CENTIMETERS;
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unitStr);
        }
    }
}
