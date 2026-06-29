package com.bridgelabz.quantitymeasurement;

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

    public static double demonstrateLengthConversion(double value, LengthUnit fromUnit, LengthUnit toUnit) {
        return QuantityLength.convert(value, fromUnit, toUnit);
    }

    public static QuantityLength demonstrateLengthConversion(QuantityLength quantity, LengthUnit targetUnit) {
        return quantity.convertTo(targetUnit);
    }

    public static boolean demonstrateLengthEquality(QuantityLength q1, QuantityLength q2) {
        if (q1 == null) {
            return q2 == null;
        }
        return q1.equals(q2);
    }

    public static boolean demonstrateLengthComparison(double v1, LengthUnit u1, double v2, LengthUnit u2) {
        QuantityLength q1 = new QuantityLength(v1, u1);
        QuantityLength q2 = new QuantityLength(v2, u2);
        return demonstrateLengthEquality(q1, q2);
    }

    public static QuantityLength demonstrateLengthAddition(QuantityLength q1, QuantityLength q2) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.add(q2);
    }

    public static QuantityLength demonstrateLengthAddition(QuantityLength q1, QuantityLength q2, LengthUnit targetUnit) {
        if (q1 == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        return q1.add(q2, targetUnit);
    }

    private static String formatQuantity(QuantityLength q) {
        double val = q.getValue();
        if (val == Math.floor(val)) {
            return "Quantity(" + (int)val + ".0, " + q.getUnit() + ")";
        }
        double rounded = Math.round(val * 1000.0) / 1000.0;
        return "Quantity(" + (val < 0 || rounded < 0 ? "-" : "") + "~" + Math.abs(rounded) + ", " + q.getUnit() + ")";
    }

    public static void main(String[] args) {
        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), FEET) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.FEET), new QuantityLength(12.0, LengthUnit.INCHES), LengthUnit.FEET)));
        System.out.println();

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), INCHES) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.FEET), new QuantityLength(12.0, LengthUnit.INCHES), LengthUnit.INCHES)));
        System.out.println();

        System.out.println("Input: add(Quantity(1.0, FEET), Quantity(12.0, INCHES), YARDS) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.FEET), new QuantityLength(12.0, LengthUnit.INCHES), LengthUnit.YARDS)));
        System.out.println();

        System.out.println("Input: add(Quantity(1.0, YARDS), Quantity(3.0, FEET), YARDS) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(1.0, LengthUnit.YARDS), new QuantityLength(3.0, LengthUnit.FEET), LengthUnit.YARDS)));
        System.out.println();

        System.out.println("Input: add(Quantity(36.0, INCHES), Quantity(1.0, YARDS), FEET) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(36.0, LengthUnit.INCHES), new QuantityLength(1.0, LengthUnit.YARDS), LengthUnit.FEET)));
        System.out.println();

        System.out.println("Input: add(Quantity(2.54, CENTIMETERS), Quantity(1.0, INCHES), CENTIMETERS) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(2.54, LengthUnit.CENTIMETERS), new QuantityLength(1.0, LengthUnit.INCHES), LengthUnit.CENTIMETERS)));
        System.out.println();

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(0.0, INCHES), YARDS) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(5.0, LengthUnit.FEET), new QuantityLength(0.0, LengthUnit.INCHES), LengthUnit.YARDS)));
        System.out.println();

        System.out.println("Input: add(Quantity(5.0, FEET), Quantity(-2.0, FEET), INCHES) → Output: " + formatQuantity(demonstrateLengthAddition(new QuantityLength(5.0, LengthUnit.FEET), new QuantityLength(-2.0, LengthUnit.FEET), LengthUnit.INCHES)));
    }
}
