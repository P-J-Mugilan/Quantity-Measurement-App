package com.bridgelabz.quantitymeasurement;

import java.util.function.Function;

public enum TemperatureUnit implements IMeasurable {
    CELSIUS(
        val -> val,
        val -> val
    ),
    FAHRENHEIT(
        val -> (val - 32.0) * 5.0 / 9.0,
        val -> val * 9.0 / 5.0 + 32.0
    ),
    KELVIN(
        val -> val - 273.15,
        val -> val + 273.15
    );

    private final Function<Double, Double> toCelsius;
    private final Function<Double, Double> fromCelsius;

    TemperatureUnit(Function<Double, Double> toCelsius, Function<Double, Double> fromCelsius) {
        this.toCelsius = toCelsius;
        this.fromCelsius = fromCelsius;
    }

    @Override
    public double getConversionFactor() {
        return 1.0;
    }

    @Override
    public double convertToBaseUnit(double value) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return toCelsius.apply(value);
    }

    @Override
    public double convertFromBaseUnit(double baseValue) {
        if (!Double.isFinite(baseValue)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return fromCelsius.apply(baseValue);
    }

    @Override
    public String getUnitName() {
        return this.name();
    }

    @Override
    public String getMeasurementType() {
        return "TEMPERATURE";
    }

    @Override
    public IMeasurable getUnitInstance(String unitName) {
        return fromString(unitName);
    }

    private static final SupportsArithmetic temperatureSupportsArithmetic = () -> false;

    @Override
    public boolean supportsArithmetic() {
        return temperatureSupportsArithmetic.isSupported();
    }

    @Override
    public void validateOperationSupport(String operation) {
        String opName = operation.toLowerCase();
        if (opName.equals("add")) {
            opName = "addition";
        } else if (opName.equals("subtract")) {
            opName = "subtraction";
        } else if (opName.equals("divide")) {
            opName = "division";
        }
        throw new UnsupportedOperationException("Temperature does not support " + opName);
    }

    public static TemperatureUnit fromString(String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        switch (unitStr.toLowerCase()) {
            case "celsius":
            case "c":
                return CELSIUS;
            case "fahrenheit":
            case "f":
                return FAHRENHEIT;
            case "kelvin":
            case "k":
                return KELVIN;
            default:
                throw new IllegalArgumentException("Unsupported unit: " + unitStr);
        }
    }
}
