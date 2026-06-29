package com.bridgelabz.quantitymeasurement;

public enum WeightUnit {
    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    public final double conversionFactor;

    WeightUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }

    public double convertToBaseUnit(double value) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return value * this.conversionFactor;
    }

    public double convertFromBaseUnit(double baseValue) {
        if (!Double.isFinite(baseValue)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return baseValue / this.conversionFactor;
    }

    public static WeightUnit fromString(String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        switch (unitStr.toLowerCase()) {
            case "kilogram":
            case "kilograms":
            case "kg":
                return KILOGRAM;
            case "gram":
            case "grams":
            case "g":
                return GRAM;
            case "pound":
            case "pounds":
            case "lb":
            case "lbs":
                return POUND;
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unitStr);
        }
    }
}
