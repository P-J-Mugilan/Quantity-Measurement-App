package com.bridgelabz.quantitymeasurement;

import static com.bridgelabz.quantitymeasurement.LengthUnit.*;
import static com.bridgelabz.quantitymeasurement.WeightUnit.*;
import static com.bridgelabz.quantitymeasurement.VolumeUnit.*;
import static com.bridgelabz.quantitymeasurement.TemperatureUnit.*;

public class QuantityMeasurementApp {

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

    public static void main(String[] args) {
        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), FEET) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.FEET)));
        System.out.println();

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), INCHES) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.INCHES)));
        System.out.println();

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), YARDS) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.YARDS)));
        System.out.println();

        System.out.println("Input: add(Quantity(1.0, YARDS), Quantity(3.0, FEET), YARDS) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, LengthUnit.YARDS), new Quantity<>(3.0, FEET), LengthUnit.YARDS)));
        System.out.println();

        System.out.println("Input: add(Quantity(36.0, INCHES), Quantity(1.0, YARDS), FEET) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(36.0, LengthUnit.INCHES), new Quantity<>(1.0, YARDS), LengthUnit.FEET)));
        System.out.println();

        System.out.println("Input: add(Quantity(2.54, CENTIMETERS), Quantity(1.0, INCHES), CENTIMETERS) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(2.54, LengthUnit.CENTIMETERS), new Quantity<>(1.0, LengthUnit.INCHES), LengthUnit.CENTIMETERS)));
        System.out.println();

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(0.0, INCHES), YARDS) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(5.0, LengthUnit.FEET), new Quantity<>(0.0, LengthUnit.INCHES), LengthUnit.YARDS)));
        System.out.println();

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(-2.0, FEET), INCHES) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(5.0, LengthUnit.FEET), new Quantity<>(-2.0, LengthUnit.FEET), LengthUnit.INCHES)));
        System.out.println();

        System.out.println("Equality Comparisons:");
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(1.0, KILOGRAM)) → Output: " + demonstrateEquality(new Quantity<>(1.0, WeightUnit.KILOGRAM), new Quantity<>(1.0, WeightUnit.KILOGRAM)));
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(1000.0, GRAM)) → Output: " + demonstrateEquality(new Quantity<>(1.0, WeightUnit.KILOGRAM), new Quantity<>(1000.0, WeightUnit.GRAM)));
        System.out.println("Input: Quantity(2.0, POUND).equals(Quantity(2.0, POUND)) → Output: " + demonstrateEquality(new Quantity<>(2.0, WeightUnit.POUND), new Quantity<>(2.0, WeightUnit.POUND)));
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(~2.20462, POUND)) → Output: " + demonstrateEquality(new Quantity<>(1.0, WeightUnit.KILOGRAM), new Quantity<>(2.20462, WeightUnit.POUND)));
        System.out.println("Input: Quantity(500.0, GRAM).equals(Quantity(0.5, KILOGRAM)) → Output: " + demonstrateEquality(new Quantity<>(500.0, WeightUnit.GRAM), new Quantity<>(0.5, WeightUnit.KILOGRAM)));
        System.out.println("Input: Quantity(1.0, POUND).equals(Quantity(~453.592, GRAM)) → Output: " + demonstrateEquality(new Quantity<>(1.0, WeightUnit.POUND), new Quantity<>(453.592, WeightUnit.GRAM)));
        System.out.println();

        System.out.println("Unit Conversions:");
        System.out.println("Input: Quantity(1.0, KILOGRAM).convertTo(GRAM) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(1.0, WeightUnit.KILOGRAM), WeightUnit.GRAM)));
        System.out.println("Input: Quantity(2.0, POUND).convertTo(KILOGRAM) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(2.0, WeightUnit.POUND), WeightUnit.KILOGRAM)));
        System.out.println("Input: Quantity(500.0, GRAM).convertTo(POUND) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(500.0, WeightUnit.GRAM), WeightUnit.POUND)));
        System.out.println("Input: Quantity(0.0, KILOGRAM).convertTo(GRAM) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(0.0, WeightUnit.KILOGRAM), WeightUnit.GRAM)));
        System.out.println();

        System.out.println("Addition Operations (Implicit Target Unit):");
        System.out.println("Input: Quantity(1.0, KILOGRAM).add(Quantity(2.0, KILOGRAM)) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, WeightUnit.KILOGRAM), new Quantity<>(2.0, WeightUnit.KILOGRAM))));
        System.out.println("Input: Quantity(1.0, KILOGRAM).add(Quantity(1000.0, GRAM)) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, WeightUnit.KILOGRAM), new Quantity<>(1000.0, WeightUnit.GRAM))));
        System.out.println("Input: Quantity(500.0, GRAM).add(Quantity(0.5, KILOGRAM)) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(500.0, WeightUnit.GRAM), new Quantity<>(0.5, WeightUnit.KILOGRAM))));
        System.out.println();

        System.out.println("Addition Operations (Explicit Target Unit):");
        System.out.println("Input: Quantity(1.0, KILOGRAM).add(Quantity(1000.0, GRAM), GRAM) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, WeightUnit.KILOGRAM), new Quantity<>(1000.0, WeightUnit.GRAM), WeightUnit.GRAM)));
        System.out.println("Input: Quantity(1.0, POUND).add(Quantity(453.592, GRAM), POUND) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(1.0, WeightUnit.POUND), new Quantity<>(453.592, WeightUnit.GRAM), WeightUnit.POUND)));
        System.out.println("Input: Quantity(2.0, KILOGRAM).add(Quantity(4.0, POUND), KILOGRAM) → Output: " + formatQuantity(demonstrateAddition(new Quantity<>(2.0, WeightUnit.KILOGRAM), new Quantity<>(4.0, WeightUnit.POUND), WeightUnit.KILOGRAM)));
        System.out.println();

        System.out.println("Category Incompatibility:");
        System.out.println("Input: Quantity(1.0, KILOGRAM).equals(Quantity(1.0, FOOT)) → Output: " + demonstrateEquality(new Quantity<>(1.0, WeightUnit.KILOGRAM), new Quantity<>(1.0, LengthUnit.FEET)));

        System.out.println();
        System.out.println("Subtraction with Implicit Target Unit:");
        System.out.println("Input: new Quantity<>(10.0, FEET).subtract(new Quantity<>(6.0, INCHES)) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(10.0, FEET), new Quantity<>(6.0, INCHES))));
        System.out.println("Input: new Quantity<>(10.0, KILOGRAM).subtract(new Quantity<>(5000.0, GRAM)) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(10.0, KILOGRAM), new Quantity<>(5000.0, GRAM))));
        System.out.println("Input: new Quantity<>(5.0, LITERS).subtract(new Quantity<>(500.0, MILLILITERS)) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(5.0, LITERS), new Quantity<>(500.0, MILLILITERS))));
        System.out.println();

        System.out.println("Subtraction with Explicit Target Unit:");
        System.out.println("Input: new Quantity<>(10.0, FEET).subtract(new Quantity<>(6.0, INCHES), INCHES) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(10.0, FEET), new Quantity<>(6.0, INCHES), INCHES)));
        System.out.println("Input: new Quantity<>(10.0, KILOGRAM).subtract(new Quantity<>(5000.0, GRAM), GRAM) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(10.0, KILOGRAM), new Quantity<>(5000.0, GRAM), GRAM)));
        System.out.println("Input: new Quantity<>(5.0, LITERS).subtract(new Quantity<>(2.0, LITERS), MILLILITERS) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(5.0, LITERS), new Quantity<>(2.0, LITERS), MILLILITERS)));
        System.out.println();

        System.out.println("Subtraction Resulting in Negative Values:");
        System.out.println("Input: new Quantity<>(5.0, FEET).subtract(new Quantity<>(10.0, FEET)) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(5.0, FEET), new Quantity<>(10.0, FEET))));
        System.out.println("Input: new Quantity<>(2.0, KILOGRAM).subtract(new Quantity<>(5.0, KILOGRAM)) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(2.0, KILOGRAM), new Quantity<>(5.0, KILOGRAM))));
        System.out.println();

        System.out.println("Subtraction Resulting in Zero:");
        System.out.println("Input: new Quantity<>(10.0, FEET).subtract(new Quantity<>(120.0, INCHES)) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(10.0, FEET), new Quantity<>(120.0, INCHES))));
        System.out.println("Input: new Quantity<>(1.0, LITERS).subtract(new Quantity<>(1000.0, MILLILITERS)) → Output: " + formatQuantity(demonstrateSubtraction(new Quantity<>(1.0, LITERS), new Quantity<>(1000.0, MILLILITERS))));
        System.out.println();

        System.out.println("Division Operations:");
        System.out.println("Input: new Quantity<>(10.0, FEET).divide(new Quantity<>(2.0, FEET)) → Output: " + demonstrateDivision(new Quantity<>(10.0, FEET), new Quantity<>(2.0, FEET)));
        System.out.println("Input: new Quantity<>(10.0, FEET).divide(new Quantity<>(5.0, FEET)) → Output: " + demonstrateDivision(new Quantity<>(10.0, FEET), new Quantity<>(5.0, FEET)));
        System.out.println("Input: new Quantity<>(24.0, INCHES).divide(new Quantity<>(2.0, FEET)) → Output: " + demonstrateDivision(new Quantity<>(24.0, INCHES), new Quantity<>(2.0, FEET)));
        System.out.println("Input: new Quantity<>(10.0, KILOGRAM).divide(new Quantity<>(5.0, KILOGRAM)) → Output: " + demonstrateDivision(new Quantity<>(10.0, KILOGRAM), new Quantity<>(5.0, KILOGRAM)));
        System.out.println("Input: new Quantity<>(5.0, LITERS).divide(new Quantity<>(10.0, LITERS)) → Output: " + demonstrateDivision(new Quantity<>(5.0, LITERS), new Quantity<>(10.0, LITERS)));
        System.out.println();

        System.out.println("Division with Different Units (Same Category):");
        System.out.println("Input: new Quantity<>(12.0, INCHES).divide(new Quantity<>(1.0, FEET)) → Output: " + demonstrateDivision(new Quantity<>(12.0, INCHES), new Quantity<>(1.0, FEET)));
        System.out.println("Input: new Quantity<>(2000.0, GRAM).divide(new Quantity<>(1.0, KILOGRAM)) → Output: " + demonstrateDivision(new Quantity<>(2000.0, GRAM), new Quantity<>(1.0, KILOGRAM)));
        System.out.println("Input: new Quantity<>(1000.0, MILLILITERS).divide(new Quantity<>(1.0, LITERS)) → Output: " + demonstrateDivision(new Quantity<>(1000.0, MILLILITERS), new Quantity<>(1.0, LITERS)));
        System.out.println();

        System.out.println("Error Cases:");
        try {
            System.out.print("Input: new Quantity<>(10.0, FEET).subtract(null) → Output: ");
            new Quantity<>(10.0, FEET).subtract(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Throws IllegalArgumentException");
        }
        try {
            System.out.print("Input: new Quantity<>(10.0, FEET).divide(new Quantity<>(0.0, FEET)) → Output: ");
            new Quantity<>(10.0, FEET).divide(new Quantity<>(0.0, FEET));
        } catch (ArithmeticException e) {
            System.out.println("Throws ArithmeticException");
        }
        try {
            System.out.print("Input: new Quantity<>(10.0, FEET).subtract(new Quantity<>(5.0, KILOGRAM)) → Output: ");
            Quantity rawLength = new Quantity<>(10.0, FEET);
            Quantity rawWeight = new Quantity<>(5.0, WeightUnit.KILOGRAM);
            rawLength.subtract(rawWeight);
        } catch (IllegalArgumentException e) {
            System.out.println("Throws IllegalArgumentException (cross-category)");
        }

        System.out.println();
        System.out.println("Temperature Equality Comparisons:");
        System.out.println("Input: new Quantity<>(0.0, CELSIUS).equals(new Quantity<>(32.0, FAHRENHEIT)) → Output: " + demonstrateEquality(new Quantity<>(0.0, CELSIUS), new Quantity<>(32.0, FAHRENHEIT)));
        System.out.println("Input: new Quantity<>(273.15, KELVIN).equals(new Quantity<>(0.0, CELSIUS)) → Output: " + demonstrateEquality(new Quantity<>(273.15, KELVIN), new Quantity<>(0.0, CELSIUS)));
        System.out.println("Input: new Quantity<>(212.0, FAHRENHEIT).equals(new Quantity<>(100.0, CELSIUS)) → Output: " + demonstrateEquality(new Quantity<>(212.0, FAHRENHEIT), new Quantity<>(100.0, CELSIUS)));
        System.out.println("Input: new Quantity<>(100.0, CELSIUS).equals(new Quantity<>(373.15, KELVIN)) → Output: " + demonstrateEquality(new Quantity<>(100.0, CELSIUS), new Quantity<>(373.15, KELVIN)));
        System.out.println("Input: new Quantity<>(50.0, CELSIUS).equals(new Quantity<>(122.0, FAHRENHEIT)) → Output: " + demonstrateEquality(new Quantity<>(50.0, CELSIUS), new Quantity<>(122.0, FAHRENHEIT)));
        System.out.println();

        System.out.println("Temperature Conversions:");
        System.out.println("Input: new Quantity<>(100.0, CELSIUS).convertTo(FAHRENHEIT) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(100.0, CELSIUS), FAHRENHEIT)));
        System.out.println("Input: new Quantity<>(32.0, FAHRENHEIT).convertTo(CELSIUS) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(32.0, FAHRENHEIT), CELSIUS)));
        System.out.println("Input: new Quantity<>(273.15, KELVIN).convertTo(CELSIUS) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(273.15, KELVIN), CELSIUS)));
        System.out.println("Input: new Quantity<>(0.0, CELSIUS).convertTo(KELVIN) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(0.0, CELSIUS), KELVIN)));
        System.out.println("Input: new Quantity<>(-40.0, CELSIUS).convertTo(FAHRENHEIT) → Output: " + formatQuantity(demonstrateConversion(new Quantity<>(-40.0, CELSIUS), FAHRENHEIT)));
        System.out.println();

        System.out.println("Unsupported Operations (Error Handling):");
        try {
            System.out.print("Input: new Quantity<>(100.0, CELSIUS).add(new Quantity<>(50.0, CELSIUS)) → Output: ");
            new Quantity<>(100.0, CELSIUS).add(new Quantity<>(50.0, CELSIUS));
        } catch (UnsupportedOperationException e) {
            System.out.println("Throws UnsupportedOperationException: \"" + e.getMessage() + "\"");
        }
        try {
            System.out.print("Input: new Quantity<>(100.0, CELSIUS).subtract(new Quantity<>(50.0, CELSIUS)) → Output: ");
            new Quantity<>(100.0, CELSIUS).subtract(new Quantity<>(50.0, CELSIUS));
        } catch (UnsupportedOperationException e) {
            System.out.println("Throws UnsupportedOperationException: \"" + e.getMessage() + "\"");
        }
        try {
            System.out.print("Input: new Quantity<>(100.0, CELSIUS).divide(new Quantity<>(50.0, CELSIUS)) → Output: ");
            new Quantity<>(100.0, CELSIUS).divide(new Quantity<>(50.0, CELSIUS));
        } catch (UnsupportedOperationException e) {
            System.out.println("Throws UnsupportedOperationException: \"" + e.getMessage() + "\"");
        }
        System.out.println();

        System.out.println("Cross-Category Prevention:");
        System.out.println("Input: new Quantity<>(100.0, CELSIUS).equals(new Quantity<>(100.0, FEET)) → Output: " + demonstrateEquality(new Quantity<>(100.0, CELSIUS), new Quantity<>(100.0, FEET)));
        System.out.println();

        System.out.println("Temperature Comparisons with Other Categories:");
        System.out.println("Input: new Quantity<>(50.0, CELSIUS).equals(new Quantity<>(50.0, KILOGRAM)) → Output: " + demonstrateEquality(new Quantity<>(50.0, CELSIUS), new Quantity<>(50.0, KILOGRAM)));
    }
}
