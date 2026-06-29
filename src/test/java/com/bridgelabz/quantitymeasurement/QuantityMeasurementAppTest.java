package com.bridgelabz.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static com.bridgelabz.quantitymeasurement.LengthUnit.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_SameValue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(feet1, feet2);
    }

    @Test
    void testEquality_DifferentValue() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(2.0);
        assertNotEquals(feet1, feet2);
    }

    @Test
    void testEquality_NullComparison() {
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);
        assertNotEquals(null, feet);
    }

    @Test
    void testEquality_NonNumericInput() {
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);
        assertNotEquals("1.0 ft", feet);
    }

    @Test
    void testEquality_SameReference() {
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(feet, feet);
    }

    @Test
    void testInchesEquality_SameValue() {
        QuantityMeasurementApp.Inches inches1 = new QuantityMeasurementApp.Inches(1.0);
        QuantityMeasurementApp.Inches inches2 = new QuantityMeasurementApp.Inches(1.0);
        assertEquals(inches1, inches2);
    }

    @Test
    void testInchesEquality_DifferentValue() {
        QuantityMeasurementApp.Inches inches1 = new QuantityMeasurementApp.Inches(1.0);
        QuantityMeasurementApp.Inches inches2 = new QuantityMeasurementApp.Inches(2.0);
        assertNotEquals(inches1, inches2);
    }

    @Test
    void testInchesEquality_NullComparison() {
        QuantityMeasurementApp.Inches inches = new QuantityMeasurementApp.Inches(1.0);
        assertNotEquals(null, inches);
    }

    @Test
    void testInchesEquality_NonNumericInput() {
        QuantityMeasurementApp.Inches inches = new QuantityMeasurementApp.Inches(1.0);
        assertNotEquals("1.0 inch", inches);
    }

    @Test
    void testInchesEquality_SameReference() {
        QuantityMeasurementApp.Inches inches = new QuantityMeasurementApp.Inches(1.0);
        assertEquals(inches, inches);
    }

    @Test
    void testEquality_FeetAndInchesDifferentType() {
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Inches inches = new QuantityMeasurementApp.Inches(1.0);
        assertNotEquals(feet, inches);
    }

    @Test
    void testEquality_FeetToFeet_SameValue() {
        Quantity q1 = new Quantity(1.0, "feet");
        Quantity q2 = new Quantity(1.0, "feet");
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_InchToInch_SameValue() {
        Quantity q1 = new Quantity(1.0, "inch");
        Quantity q2 = new Quantity(1.0, "inch");
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_FeetToInch_EquivalentValue() {
        Quantity q1 = new Quantity(1.0, "feet");
        Quantity q2 = new Quantity(12.0, "inch");
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_InchToFeet_EquivalentValue() {
        Quantity q1 = new Quantity(12.0, "inch");
        Quantity q2 = new Quantity(1.0, "feet");
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_FeetToFeet_DifferentValue() {
        Quantity q1 = new Quantity(1.0, "feet");
        Quantity q2 = new Quantity(2.0, "feet");
        assertNotEquals(q1, q2);
    }

    @Test
    void testEquality_InchToInch_DifferentValue() {
        Quantity q1 = new Quantity(1.0, "inch");
        Quantity q2 = new Quantity(2.0, "inch");
        assertNotEquals(q1, q2);
    }

    @Test
    void testEquality_InvalidUnit() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, "invalid-unit"));
    }

    @Test
    void testEquality_NullUnit() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, (String) null));
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, (LengthUnit) null));
    }

    @Test
    void testQuantityEquality_SameReference() {
        Quantity q = new Quantity(1.0, "feet");
        assertEquals(q, q);
    }

    @Test
    void testQuantityEquality_NullComparison() {
        Quantity q = new Quantity(1.0, "feet");
        assertNotEquals(null, q);
    }

    @Test
    void testEquality_YardToYard_SameValue() {
        Quantity q1 = new Quantity(1.0, YARDS);
        Quantity q2 = new Quantity(1.0, YARDS);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_YardToYard_DifferentValue() {
        Quantity q1 = new Quantity(1.0, YARDS);
        Quantity q2 = new Quantity(2.0, YARDS);
        assertNotEquals(q1, q2);
    }

    @Test
    void testEquality_YardToFeet_EquivalentValue() {
        Quantity q1 = new Quantity(1.0, YARDS);
        Quantity q2 = new Quantity(3.0, FEET);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_FeetToYard_EquivalentValue() {
        Quantity q1 = new Quantity(3.0, FEET);
        Quantity q2 = new Quantity(1.0, YARDS);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_YardToInches_EquivalentValue() {
        Quantity q1 = new Quantity(1.0, YARDS);
        Quantity q2 = new Quantity(36.0, INCHES);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_InchesToYard_EquivalentValue() {
        Quantity q1 = new Quantity(36.0, INCHES);
        Quantity q2 = new Quantity(1.0, YARDS);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_YardToFeet_NonEquivalentValue() {
        Quantity q1 = new Quantity(1.0, YARDS);
        Quantity q2 = new Quantity(2.0, FEET);
        assertNotEquals(q1, q2);
    }

    @Test
    void testEquality_centimetersToInches_EquivalentValue() {
        Quantity q1 = new Quantity(1.0, CENTIMETERS);
        Quantity q2 = new Quantity(0.393701, INCHES);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_centimetersToFeet_NonEquivalentValue() {
        Quantity q1 = new Quantity(1.0, CENTIMETERS);
        Quantity q2 = new Quantity(1.0, FEET);
        assertNotEquals(q1, q2);
    }

    @Test
    void testEquality_MultiUnit_TransitiveProperty() {
        Quantity a = new Quantity(1.0, YARDS);
        Quantity b = new Quantity(3.0, FEET);
        Quantity c = new Quantity(36.0, INCHES);
        assertEquals(a, b);
        assertEquals(b, c);
        assertEquals(a, c);
    }

    @Test
    void testEquality_YardWithNullUnit() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, (LengthUnit) null));
    }

    @Test
    void testEquality_YardSameReference() {
        Quantity q = new Quantity(1.0, YARDS);
        assertEquals(q, q);
    }

    @Test
    void testEquality_YardNullComparison() {
        Quantity q = new Quantity(1.0, YARDS);
        assertNotEquals(null, q);
    }

    @Test
    void testEquality_CentimetersWithNullUnit() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, (LengthUnit) null));
    }

    @Test
    void testEquality_CentimetersSameReference() {
        Quantity q = new Quantity(1.0, CENTIMETERS);
        assertEquals(q, q);
    }

    @Test
    void testEquality_CentimetersNullComparison() {
        Quantity q = new Quantity(1.0, CENTIMETERS);
        assertNotEquals(null, q);
    }

    @Test
    void testEquality_AllUnits_ComplexScenario() {
        Quantity q1 = new Quantity(2.0, YARDS);
        Quantity q2 = new Quantity(6.0, FEET);
        Quantity q3 = new Quantity(72.0, INCHES);
        assertEquals(q1, q2);
        assertEquals(q2, q3);
        assertEquals(q1, q3);
    }

    @Test
    void testConversion_FeetToInches() {
        assertEquals(12.0, QuantityLength.convert(1.0, FEET, INCHES), 1e-6);
    }

    @Test
    void testConversion_InchesToFeet() {
        assertEquals(2.0, QuantityLength.convert(24.0, INCHES, FEET), 1e-6);
    }

    @Test
    void testConversion_YardsToInches() {
        assertEquals(36.0, QuantityLength.convert(1.0, YARDS, INCHES), 1e-6);
    }

    @Test
    void testConversion_InchesToYards() {
        assertEquals(2.0, QuantityLength.convert(72.0, INCHES, YARDS), 1e-6);
    }

    @Test
    void testConversion_CentimetersToInches() {
        assertEquals(1.0, QuantityLength.convert(2.54, CENTIMETERS, INCHES), 1e-6);
    }

    @Test
    void testConversion_FeatToYard() {
        assertEquals(2.0, QuantityLength.convert(6.0, FEET, YARDS), 1e-6);
    }

    @Test
    void testConversion_RoundTrip_PreservesValue() {
        double v = 15.0;
        double converted = QuantityLength.convert(v, FEET, INCHES);
        double roundTrip = QuantityLength.convert(converted, INCHES, FEET);
        assertEquals(v, roundTrip, 1e-6);
    }

    @Test
    void testConversion_ZeroValue() {
        assertEquals(0.0, QuantityLength.convert(0.0, FEET, INCHES), 1e-6);
    }

    @Test
    void testConversion_NegativeValue() {
        assertEquals(-12.0, QuantityLength.convert(-1.0, FEET, INCHES), 1e-6);
    }

    @Test
    void testConversion_InvalidUnit_Throws() {
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(1.0, null, INCHES));
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(1.0, FEET, null));
    }

    @Test
    void testConversion_NaNOrInfinite_Throws() {
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(Double.NaN, FEET, INCHES));
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(Double.POSITIVE_INFINITY, FEET, INCHES));
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.convert(Double.NEGATIVE_INFINITY, FEET, INCHES));
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(Double.NaN, FEET));
    }

    @Test
    void testConversion_PrecisionTolerance() {
        double result = QuantityLength.convert(1.0, CENTIMETERS, INCHES);
        assertTrue(Math.abs(result - 0.393701) < 1e-6);
    }

    @Test
    void testConvertToInstanceMethod() {
        QuantityLength q = new QuantityLength(1.0, FEET);
        QuantityLength converted = q.convertTo(INCHES);
        assertEquals(INCHES, converted.getUnit());
        assertEquals(12.0, converted.getValue(), 1e-6);
    }

    @Test
    void testAddition_SameUnit_FeetPlusFeet() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(2.0, FEET);
        QuantityLength result = l1.add(l2);
        assertEquals(FEET, result.getUnit());
        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_SameUnit_InchPlusInch() {
        QuantityLength l1 = new QuantityLength(6.0, INCHES);
        QuantityLength l2 = new QuantityLength(6.0, INCHES);
        QuantityLength result = l1.add(l2);
        assertEquals(INCHES, result.getUnit());
        assertEquals(12.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_CrossUnit_FeetPlusInches() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2);
        assertEquals(FEET, result.getUnit());
        assertEquals(2.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_CrossUnit_InchPlusFeet() {
        QuantityLength l1 = new QuantityLength(12.0, INCHES);
        QuantityLength l2 = new QuantityLength(1.0, FEET);
        QuantityLength result = l1.add(l2);
        assertEquals(INCHES, result.getUnit());
        assertEquals(24.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_CrossUnit_YardPlusFeet() {
        QuantityLength l1 = new QuantityLength(1.0, YARDS);
        QuantityLength l2 = new QuantityLength(3.0, FEET);
        QuantityLength result = l1.add(l2);
        assertEquals(YARDS, result.getUnit());
        assertEquals(2.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_CrossUnit_CentimeterPlusInch() {
        QuantityLength l1 = new QuantityLength(2.54, CENTIMETERS);
        QuantityLength l2 = new QuantityLength(1.0, INCHES);
        QuantityLength result = l1.add(l2);
        assertEquals(CENTIMETERS, result.getUnit());
        assertEquals(5.08, result.getValue(), 1e-2);
    }

    @Test
    void testAddition_Commutativity() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength r1 = l1.add(l2);
        QuantityLength r2 = l2.add(l1);
        assertEquals(r1, r2);
    }

    @Test
    void testAddition_WithZero() {
        QuantityLength l1 = new QuantityLength(5.0, FEET);
        QuantityLength l2 = new QuantityLength(0.0, INCHES);
        QuantityLength result = l1.add(l2);
        assertEquals(FEET, result.getUnit());
        assertEquals(5.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_NegativeValues() {
        QuantityLength l1 = new QuantityLength(5.0, FEET);
        QuantityLength l2 = new QuantityLength(-2.0, FEET);
        QuantityLength result = l1.add(l2);
        assertEquals(FEET, result.getUnit());
        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_NullSecondOperand() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        assertThrows(IllegalArgumentException.class, () -> l1.add(null));
    }

    @Test
    void testAddition_LargeValues() {
        QuantityLength l1 = new QuantityLength(1e6, FEET);
        QuantityLength l2 = new QuantityLength(1e6, FEET);
        QuantityLength result = l1.add(l2);
        assertEquals(FEET, result.getUnit());
        assertEquals(2e6, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_SmallValues() {
        QuantityLength l1 = new QuantityLength(0.001, FEET);
        QuantityLength l2 = new QuantityLength(0.002, FEET);
        QuantityLength result = l1.add(l2);
        assertEquals(FEET, result.getUnit());
        assertEquals(0.003, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Feet() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2, FEET);
        assertEquals(FEET, result.getUnit());
        assertEquals(2.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Inches() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2, INCHES);
        assertEquals(INCHES, result.getUnit());
        assertEquals(24.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Yards() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2, YARDS);
        assertEquals(YARDS, result.getUnit());
        assertEquals(2.0 / 3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Centimeters() {
        QuantityLength l1 = new QuantityLength(1.0, INCHES);
        QuantityLength l2 = new QuantityLength(1.0, INCHES);
        QuantityLength result = l1.add(l2, CENTIMETERS);
        assertEquals(CENTIMETERS, result.getUnit());
        assertEquals(5.08, result.getValue(), 1e-2);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsFirstOperand() {
        QuantityLength l1 = new QuantityLength(2.0, YARDS);
        QuantityLength l2 = new QuantityLength(3.0, FEET);
        QuantityLength result = l1.add(l2, YARDS);
        assertEquals(YARDS, result.getUnit());
        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsSecondOperand() {
        QuantityLength l1 = new QuantityLength(2.0, YARDS);
        QuantityLength l2 = new QuantityLength(3.0, FEET);
        QuantityLength result = l1.add(l2, FEET);
        assertEquals(FEET, result.getUnit());
        assertEquals(9.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Commutativity() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength r1 = l1.add(l2, YARDS);
        QuantityLength r2 = l2.add(l1, YARDS);
        assertEquals(r1, r2);
    }

    @Test
    void testAddition_ExplicitTargetUnit_WithZero() {
        QuantityLength l1 = new QuantityLength(5.0, FEET);
        QuantityLength l2 = new QuantityLength(0.0, INCHES);
        QuantityLength result = l1.add(l2, YARDS);
        assertEquals(YARDS, result.getUnit());
        assertEquals(5.0 / 3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_NegativeValues() {
        QuantityLength l1 = new QuantityLength(5.0, FEET);
        QuantityLength l2 = new QuantityLength(-2.0, FEET);
        QuantityLength result = l1.add(l2, INCHES);
        assertEquals(INCHES, result.getUnit());
        assertEquals(36.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_NullTargetUnit() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        assertThrows(IllegalArgumentException.class, () -> l1.add(l2, null));
    }

    @Test
    void testAddition_ExplicitTargetUnit_LargeToSmallScale() {
        QuantityLength l1 = new QuantityLength(1000.0, FEET);
        QuantityLength l2 = new QuantityLength(500.0, FEET);
        QuantityLength result = l1.add(l2, INCHES);
        assertEquals(INCHES, result.getUnit());
        assertEquals(18000.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SmallToLargeScale() {
        QuantityLength l1 = new QuantityLength(12.0, INCHES);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2, YARDS);
        assertEquals(YARDS, result.getUnit());
        assertEquals(2.0 / 3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_AllUnitCombinations() {
        double sum1 = QuantityLength.add(1.0, YARDS, 3.0, FEET, INCHES);
        assertEquals(72.0, sum1, 1e-6);

        double sum2 = QuantityLength.add(2.54, CENTIMETERS, 1.0, INCHES, FEET);
        assertEquals(2.0 / 12.0, sum2, 1e-6);
    }

    @Test
    void testAddition_ExplicitTargetUnit_PrecisionTolerance() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2, YARDS);
        assertTrue(Math.abs(result.getValue() - 0.666667) < 1e-3);
    }

    @Test
    void testLengthUnitEnum_FeetConstant() {
        assertEquals(1.0, FEET.getConversionFactor());
    }

    @Test
    void testLengthUnitEnum_InchesConstant() {
        assertEquals(1.0 / 12.0, INCHES.getConversionFactor(), 1e-6);
    }

    @Test
    void testLengthUnitEnum_YardsConstant() {
        assertEquals(3.0, YARDS.getConversionFactor());
    }

    @Test
    void testLengthUnitEnum_CentimetersConstant() {
        assertEquals(0.393701 / 12.0, CENTIMETERS.getConversionFactor(), 1e-6);
    }

    @Test
    void testConvertToBaseUnit_FeetToFeet() {
        assertEquals(5.0, FEET.convertToBaseUnit(5.0), 1e-6);
    }

    @Test
    void testConvertToBaseUnit_InchesToFeet() {
        assertEquals(1.0, INCHES.convertToBaseUnit(12.0), 1e-6);
    }

    @Test
    void testConvertToBaseUnit_YardsToFeet() {
        assertEquals(3.0, YARDS.convertToBaseUnit(1.0), 1e-6);
    }

    @Test
    void testConvertToBaseUnit_CentimetersToFeet() {
        assertEquals(1.0, CENTIMETERS.convertToBaseUnit(30.48), 1e-2);
    }

    @Test
    void testConvertFromBaseUnit_FeetToFeet() {
        assertEquals(2.0, FEET.convertFromBaseUnit(2.0), 1e-6);
    }

    @Test
    void testConvertFromBaseUnit_FeetToInches() {
        assertEquals(12.0, INCHES.convertFromBaseUnit(1.0), 1e-6);
    }

    @Test
    void testConvertFromBaseUnit_FeetToYards() {
        assertEquals(1.0, YARDS.convertFromBaseUnit(3.0), 1e-6);
    }

    @Test
    void testConvertFromBaseUnit_FeetToCentimeters() {
        assertEquals(30.48, CENTIMETERS.convertFromBaseUnit(1.0), 1e-2);
    }

    @Test
    void testQuantityLengthRefactored_Equality() {
        Quantity q1 = new Quantity(1.0, FEET);
        Quantity q2 = new Quantity(12.0, INCHES);
        assertEquals(q1, q2);
    }

    @Test
    void testQuantityLengthRefactored_ConvertTo() {
        Quantity q1 = new Quantity(1.0, FEET);
        QuantityLength converted = q1.convertTo(INCHES);
        assertEquals(INCHES, converted.getUnit());
        assertEquals(12.0, converted.getValue(), 1e-6);
    }

    @Test
    void testQuantityLengthRefactored_Add() {
        Quantity q1 = new Quantity(1.0, FEET);
        QuantityLength sum = q1.add(new Quantity(12.0, INCHES));
        assertEquals(FEET, sum.getUnit());
        assertEquals(2.0, sum.getValue(), 1e-6);
    }

    @Test
    void testQuantityLengthRefactored_AddWithTargetUnit() {
        Quantity q1 = new Quantity(1.0, FEET);
        QuantityLength sum = q1.add(new Quantity(12.0, INCHES), YARDS);
        assertEquals(YARDS, sum.getUnit());
        assertEquals(2.0 / 3.0, sum.getValue(), 1e-6);
    }

    @Test
    void testQuantityLengthRefactored_NullUnit() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, (LengthUnit) null));
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, (String) null));
    }

    @Test
    void testQuantityLengthRefactored_InvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(Double.NaN, FEET));
    }

    @Test
    void testBackwardCompatibility_UC1EqualityTests() {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(feet1, feet2);
    }

    @Test
    void testBackwardCompatibility_UC5ConversionTests() {
        double result = QuantityLength.convert(1.0, FEET, INCHES);
        assertEquals(12.0, result, 1e-6);
    }

    @Test
    void testBackwardCompatibility_UC6AdditionTests() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2);
        assertEquals(FEET, result.getUnit());
        assertEquals(2.0, result.getValue(), 1e-6);
    }

    @Test
    void testBackwardCompatibility_UC7AdditionWithTargetUnitTests() {
        QuantityLength l1 = new QuantityLength(1.0, FEET);
        QuantityLength l2 = new QuantityLength(12.0, INCHES);
        QuantityLength result = l1.add(l2, YARDS);
        assertEquals(YARDS, result.getUnit());
        assertEquals(2.0 / 3.0, result.getValue(), 1e-6);
    }

    @Test
    void testArchitecturalScalability_MultipleCategories() {
        double kilogramsInBase = WeightUnit.KILOGRAMS.convertToBaseUnit(2.5);
        assertEquals(2500.0, kilogramsInBase, 1e-6);

        double gramsFromBase = WeightUnit.GRAMS.convertFromBaseUnit(2500.0);
        assertEquals(2500.0, gramsFromBase, 1e-6);

        double tonnesInBase = WeightUnit.TONNES.convertToBaseUnit(1.5);
        assertEquals(1500000.0, tonnesInBase, 1e-6);
    }

    @Test
    void testRoundTripConversion_RefactoredDesign() {
        double value = 10.0;
        double toBase = YARDS.convertToBaseUnit(value);
        double back = YARDS.convertFromBaseUnit(toBase);
        assertEquals(value, back, 1e-6);
    }

    @Test
    void testUnitImmutability() {
        try {
            java.lang.reflect.Field field = LengthUnit.class.getField("conversionFactor");
            assertTrue(java.lang.reflect.Modifier.isFinal(field.getModifiers()));
        } catch (NoSuchFieldException e) {
            fail("conversionFactor field not found");
        }
    }
}

enum WeightUnit {
    GRAMS(1.0),
    KILOGRAMS(1000.0),
    TONNES(1000000.0);

    public final double conversionFactor;

    WeightUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double convertToBaseUnit(double value) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return value * this.conversionFactor;
    }

    public double convertFromBaseUnit(double baseValue) {
        if (!Double.isFinite(baseValue)) {
            throw new IllegalArgumentException("Value must be a finite number");
        }
        return baseValue / this.conversionFactor;
    }
}

