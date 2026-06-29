package com.bridgelabz.quantitymeasurement;

public interface IMeasurable {
    double getConversionFactor();
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
    String getUnitName();
    String getMeasurementType();
    IMeasurable getUnitInstance(String unitName);

    static IMeasurable getUnitInstanceByName(String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        try {
            return LengthUnit.fromString(unitStr);
        } catch (IllegalArgumentException e) {}
        try {
            return WeightUnit.fromString(unitStr);
        } catch (IllegalArgumentException e) {}
        try {
            return VolumeUnit.fromString(unitStr);
        } catch (IllegalArgumentException e) {}
        try {
            return TemperatureUnit.fromString(unitStr);
        } catch (IllegalArgumentException e) {}
        throw new IllegalArgumentException("Unsupported unit: " + unitStr);
    }

    @FunctionalInterface
    public interface SupportsArithmetic {
        boolean isSupported();
    }

    SupportsArithmetic supportsArithmetic = () -> true;

    default boolean supportsArithmetic() {
        return supportsArithmetic.isSupported();
    }

    default void validateOperationSupport(String operation) {
        // Subclasses can override to validate specific operations
    }
}
