package com.bridgelabz.quantitymeasurement;

public class Quantity extends QuantityLength {

    public Quantity(double value, LengthUnit unit) {
        super(value, unit);
    }

    public Quantity(double value, String unitStr) {
        super(value, unitStr);
    }
}
