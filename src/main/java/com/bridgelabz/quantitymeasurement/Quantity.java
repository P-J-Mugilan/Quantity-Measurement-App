package com.bridgelabz.quantitymeasurement;

public class Quantity {
    private final Object delegate;

    public Quantity(double value, LengthUnit unit) {
        this.delegate = new QuantityLength(value, unit);
    }

    public Quantity(double value, WeightUnit unit) {
        this.delegate = new QuantityWeight(value, unit);
    }

    public Quantity(double value, String unitStr) {
        if (unitStr == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        LengthUnit lengthUnit = null;
        try {
            lengthUnit = LengthUnit.fromString(unitStr);
        } catch (IllegalArgumentException e) {
            // ignore
        }

        if (lengthUnit != null) {
            this.delegate = new QuantityLength(value, lengthUnit);
        } else {
            WeightUnit weightUnit = WeightUnit.fromString(unitStr);
            this.delegate = new QuantityWeight(value, weightUnit);
        }
    }

    public Object getDelegate() {
        return delegate;
    }

    public double getValue() {
        if (delegate instanceof QuantityLength) {
            return ((QuantityLength) delegate).getValue();
        } else {
            return ((QuantityWeight) delegate).getValue();
        }
    }

    public Object getUnit() {
        if (delegate instanceof QuantityLength) {
            return ((QuantityLength) delegate).getUnit();
        } else {
            return ((QuantityWeight) delegate).getUnit();
        }
    }

    public Quantity convertTo(LengthUnit targetUnit) {
        if (delegate instanceof QuantityLength) {
            QuantityLength res = ((QuantityLength) delegate).convertTo(targetUnit);
            return new Quantity(res.getValue(), res.getUnit());
        }
        throw new IllegalArgumentException("Cannot convert weight to length");
    }

    public Quantity convertTo(WeightUnit targetUnit) {
        if (delegate instanceof QuantityWeight) {
            QuantityWeight res = ((QuantityWeight) delegate).convertTo(targetUnit);
            return new Quantity(res.getValue(), res.getUnit());
        }
        throw new IllegalArgumentException("Cannot convert length to weight");
    }

    public Quantity add(Quantity other) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (this.delegate instanceof QuantityLength && other.delegate instanceof QuantityLength) {
            QuantityLength res = ((QuantityLength) this.delegate).add((QuantityLength) other.delegate);
            return new Quantity(res.getValue(), res.getUnit());
        } else if (this.delegate instanceof QuantityWeight && other.delegate instanceof QuantityWeight) {
            QuantityWeight res = ((QuantityWeight) this.delegate).add((QuantityWeight) other.delegate);
            return new Quantity(res.getValue(), res.getUnit());
        }
        throw new IllegalArgumentException("Cannot add incompatible categories");
    }

    public Quantity add(Quantity other, LengthUnit targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (this.delegate instanceof QuantityLength && other.delegate instanceof QuantityLength) {
            QuantityLength res = ((QuantityLength) this.delegate).add((QuantityLength) other.delegate, targetUnit);
            return new Quantity(res.getValue(), res.getUnit());
        }
        throw new IllegalArgumentException("Incompatible types or target unit");
    }

    public Quantity add(Quantity other, WeightUnit targetUnit) {
        if (other == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        if (this.delegate instanceof QuantityWeight && other.delegate instanceof QuantityWeight) {
            QuantityWeight res = ((QuantityWeight) this.delegate).add((QuantityWeight) other.delegate, targetUnit);
            return new Quantity(res.getValue(), res.getUnit());
        }
        throw new IllegalArgumentException("Incompatible types or target unit");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj instanceof Quantity) {
            Quantity other = (Quantity) obj;
            return this.delegate.equals(other.delegate);
        }
        return this.delegate.equals(obj);
    }

    @Override
    public int hashCode() {
        return delegate.hashCode();
    }

    @Override
    public String toString() {
        return delegate.toString();
    }
}
