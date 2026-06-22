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

    public static void main(String[] args) {
        Quantity q1 = new Quantity(1.0, LengthUnit.YARDS);
        Quantity q2 = new Quantity(3.0, LengthUnit.FEET);
        System.out.println("Input: " + q1 + " and " + q2);
        System.out.println("Output: Equal (" + q1.equals(q2) + ")");
        System.out.println();

        Quantity q3 = new Quantity(1.0, LengthUnit.YARDS);
        Quantity q4 = new Quantity(36.0, LengthUnit.INCHES);
        System.out.println("Input: " + q3 + " and " + q4);
        System.out.println("Output: Equal (" + q3.equals(q4) + ")");
        System.out.println();

        Quantity q5 = new Quantity(2.0, LengthUnit.YARDS);
        Quantity q6 = new Quantity(2.0, LengthUnit.YARDS);
        System.out.println("Input: " + q5 + " and " + q6);
        System.out.println("Output: Equal (" + q5.equals(q6) + ")");
        System.out.println();

        Quantity q7 = new Quantity(2.0, LengthUnit.CENTIMETERS);
        Quantity q8 = new Quantity(2.0, LengthUnit.CENTIMETERS);
        System.out.println("Input: " + q7 + " and " + q8);
        System.out.println("Output: Equal (" + q7.equals(q8) + ")");
        System.out.println();

        Quantity q9 = new Quantity(1.0, LengthUnit.CENTIMETERS);
        Quantity q10 = new Quantity(0.393701, LengthUnit.INCHES);
        System.out.println("Input: " + q9 + " and " + q10);
        System.out.println("Output: Equal (" + q9.equals(q10) + ")");
    }
}
