package com.bridgelabz.quantitymeasurement;

import static com.bridgelabz.quantitymeasurement.LengthUnit.*;
import static com.bridgelabz.quantitymeasurement.WeightUnit.*;
import static com.bridgelabz.quantitymeasurement.VolumeUnit.*;
import static com.bridgelabz.quantitymeasurement.TemperatureUnit.*;

public class QuantityMeasurementApp {

    private static QuantityMeasurementApp instance;
    private final QuantityMeasurementController controller;
    private final IQuantityMeasurementRepository repository;

    private QuantityMeasurementApp() {
        this.repository = QuantityMeasurementFactory.createRepository();
        IQuantityMeasurementService service = QuantityMeasurementFactory.createService(repository);
        this.controller = QuantityMeasurementFactory.createController(service);
    }

    public static synchronized QuantityMeasurementApp getInstance() {
        if (instance == null) {
            instance = new QuantityMeasurementApp();
        }
        return instance;
    }

    public QuantityMeasurementController getController() {
        return controller;
    }

    public IQuantityMeasurementRepository getRepository() {
        return repository;
    }

    // =========================================================================
    // BACKWARD COMPATIBILITY CODE (Do not modify to ensure legacy tests pass)
    // =========================================================================

    public static class Feet {
        private final Quantity quantity;

        public Feet(double value) {
            this.quantity = new Quantity(value, LengthUnit.FEET);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Feet other = (Feet) obj;
            return this.quantity.equals(other.quantity);
        }
    }

    public static class Inches {
        private final Quantity quantity;

        public Inches(double value) {
            this.quantity = new Quantity(value, LengthUnit.INCH);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Inches other = (Inches) obj;
            return this.quantity.equals(other.quantity);
        }
    }

    public static boolean compareFeet(double f1, double f2) {
        return new Feet(f1).equals(new Feet(f2));
    }

    public static boolean compareInches(double i1, double i2) {
        return new Inches(i1).equals(new Inches(i2));
    }

    public static double demonstrateConversion(double value, IMeasurable fromUnit, IMeasurable toUnit) {
        if (fromUnit.getClass() != toUnit.getClass()) {
            throw new IllegalArgumentException("Incompatible categories");
        }
        return fromUnit.convertToBaseUnit(value) / toUnit.getConversionFactor();
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateConversion(Quantity<U> quantity, U targetUnit) {
        return quantity.convertTo(targetUnit);
    }

    public static boolean demonstrateEquality(Quantity<?> q1, Quantity<?> q2) {
        if (q1 == null) {
            return q2 == null;
        }
        return q1.equals(q2);
    }

    public static boolean demonstrateComparison(double v1, IMeasurable u1, double v2, IMeasurable u2) {
        if (u1.getClass() != u2.getClass()) {
            return false;
        }
        Quantity<IMeasurable> q1 = new Quantity<>(v1, u1);
        Quantity<IMeasurable> q2 = new Quantity<>(v2, u2);
        return demonstrateEquality(q1, q2);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateAddition(Quantity<U> q1, Quantity<U> q2) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.add(q2);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateAddition(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.add(q2, targetUnit);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateSubtraction(Quantity<U> q1, Quantity<U> q2) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.subtract(q2);
    }

    public static <U extends IMeasurable> Quantity<U> demonstrateSubtraction(Quantity<U> q1, Quantity<U> q2, U targetUnit) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.subtract(q2, targetUnit);
    }

    public static <U extends IMeasurable> double demonstrateDivision(Quantity<U> q1, Quantity<U> q2) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.divide(q2);
    }

    private static String formatQuantity(Quantity<?> q) {
        double val = q.getValue();
        if (val == Math.floor(val)) {
            return "Quantity(" + (int)val + ".0, " + q.getUnit() + ")";
        }
        double rounded = Math.round(val * 1000000.0) / 1000000.0;
        double presentationRound = Math.round(val * 1000.0) / 1000.0;
        if (presentationRound == Math.floor(presentationRound)) {
            return "Quantity(" + (int)presentationRound + ".0, " + q.getUnit() + ")";
        }
        return "Quantity(" + (val < 0 || presentationRound < 0 ? "-" : "") + "~" + Math.abs(presentationRound) + ", " + q.getUnit() + ")";
    }

    // =========================================================================
    // MAIN METHOD (N-Tier Controller Demonstrations)
    // =========================================================================

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   QUANTITY MEASUREMENT SYSTEM - N-TIER REFAC   ");
        System.out.println("==================================================");

        QuantityMeasurementApp app = QuantityMeasurementApp.getInstance();
        QuantityMeasurementController controller = app.getController();

        System.out.println("\nExample 1: Length Equality Demonstration");
        try {
            QuantityDTO first = new QuantityDTO(1.0, "FEET");
            QuantityDTO second = new QuantityDTO(12.0, "INCHES");
            QuantityDTO result = controller.performCompare(first, second);
            System.out.println("Input: equals(1.0 FEET, 12.0 INCHES) -> Output: " + result.getComparisonResult());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nExample 2: Temperature Addition Attempt");
        try {
            QuantityDTO t1 = new QuantityDTO(100.0, "CELSIUS");
            QuantityDTO t2 = new QuantityDTO(50.0, "CELSIUS");
            System.out.print("Input: add(100.0 CELSIUS, 50.0 CELSIUS) -> ");
            controller.performAdd(t1, t2, "CELSIUS");
        } catch (Exception e) {
            System.out.println("Output: Throws UnsupportedOperationException: \"" + e.getMessage() + "\"");
        }

        System.out.println("\nExample 3: Cross-Category Operation Prevention");
        try {
            QuantityDTO len = new QuantityDTO(1.0, "FEET");
            QuantityDTO wt = new QuantityDTO(1.0, "KILOGRAM");
            System.out.print("Input: add(1.0 FEET, 1.0 KILOGRAM) -> ");
            controller.performAdd(len, wt, "FEET");
        } catch (Exception e) {
            System.out.println("Output: Throws QuantityMeasurementException: \"" + e.getMessage() + "\"");
        }

        System.out.println("\n==================================================");
    }
}
