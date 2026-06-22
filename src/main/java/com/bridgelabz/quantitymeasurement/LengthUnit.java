package com.bridgelabz.quantitymeasurement;

public enum LengthUnit {
    FEET(1.0),
    INCH(1.0 / 12.0);

    public final double conversionFactor;

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor() {
        return conversionFactor;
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
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unitStr);
        }
    }
}
