package com.app.quantitymeasurement.model;

import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuantityDTO {

    public interface IMeasurableUnit {
        String getUnitName();
        String getMeasurementType();
    }

    public enum LengthUnit implements IMeasurableUnit {
        FEET, INCH, INCHES, YARDS, CENTIMETERS;

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "LENGTH";
        }
    }

    public enum WeightUnit implements IMeasurableUnit {
        KILOGRAM, GRAM, POUND;

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "WEIGHT";
        }
    }

    public enum VolumeUnit implements IMeasurableUnit {
        LITERS, LITRE, MILLILITERS, MILLILITRE, GALLONS, GALLON;

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "VOLUME";
        }
    }

    public enum TemperatureUnit implements IMeasurableUnit {
        CELSIUS, FAHRENHEIT, KELVIN;

        @Override
        public String getUnitName() {
            return this.name();
        }

        @Override
        public String getMeasurementType() {
            return "TEMPERATURE";
        }
    }

    @NotNull(message = "Value cannot be null")
    private Double value;

    @NotEmpty(message = "Unit cannot be empty")
    @Pattern(regexp = "^[A-Za-z_]+$", message = "Unit must be alphabetic letters and underscores only")
    private String unit;

    @NotEmpty(message = "Measurement type cannot be empty")
    @Pattern(regexp = "^(LENGTH|WEIGHT|VOLUME|TEMPERATURE)$", message = "Measurement type must be LENGTH, WEIGHT, VOLUME, or TEMPERATURE")
    private String measurementType;

    private boolean comparisonResult;

    public QuantityDTO(double value, String unit) {
        this.value = value;
        this.unit = unit;
    }

    public QuantityDTO(double value, IMeasurableUnit unit) {
        this.value = value;
        this.unit = unit.getUnitName();
        this.measurementType = unit.getMeasurementType();
    }

    public boolean getComparisonResult() {
        return comparisonResult;
    }

    @AssertTrue(message = "Unit is not compatible with the measurement type")
    public boolean isUnitCompatible() {
        if (unit == null || measurementType == null) {
            return true; // Let NotNull/NotEmpty validation handle it
        }
        try {
            switch (measurementType.toUpperCase()) {
                case "LENGTH":
                    LengthUnit.valueOf(unit.toUpperCase());
                    return true;
                case "WEIGHT":
                    WeightUnit.valueOf(unit.toUpperCase());
                    return true;
                case "VOLUME":
                    VolumeUnit.valueOf(unit.toUpperCase());
                    return true;
                case "TEMPERATURE":
                    TemperatureUnit.valueOf(unit.toUpperCase());
                    return true;
                default:
                    return false;
            }
        } catch (IllegalArgumentException e) {
            // Also try resolving it in the main unit system enums
            try {
                com.app.quantitymeasurement.unit.IMeasurable targetUnit = 
                        com.app.quantitymeasurement.unit.IMeasurable.getUnitInstanceByName(unit);
                return targetUnit.getMeasurementType().equalsIgnoreCase(measurementType);
            } catch (Exception ex) {
                return false;
            }
        }
    }
}
