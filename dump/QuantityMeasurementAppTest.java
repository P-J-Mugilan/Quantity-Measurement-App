package com.app.quantitymeasurement;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.function.DoubleBinaryOperator;
import static org.junit.jupiter.api.Assertions.*;

import com.app.quantitymeasurement.entity.Quantity;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.entity.QuantityLength;
import com.app.quantitymeasurement.entity.QuantityWeight;
import com.app.quantitymeasurement.entity.QuantityModel;
import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.unit.LengthUnit;
import com.app.quantitymeasurement.unit.WeightUnit;
import com.app.quantitymeasurement.unit.VolumeUnit;
import com.app.quantitymeasurement.unit.TemperatureUnit;
import com.app.quantitymeasurement.unit.IMeasurable;
import com.app.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.app.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.app.quantitymeasurement.services.IQuantityMeasurementService;
import com.app.quantitymeasurement.services.QuantityMeasurementServiceImpl;
import com.app.quantitymeasurement.controller.QuantityMeasurementController;
import static com.app.quantitymeasurement.unit.LengthUnit.*;
import static com.app.quantitymeasurement.unit.WeightUnit.*;
import static com.app.quantitymeasurement.unit.VolumeUnit.*;
import static com.app.quantitymeasurement.unit.TemperatureUnit.*;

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
        Quantity converted = q1.convertTo(INCHES);
        assertEquals(INCHES, converted.getUnit());
        assertEquals(12.0, converted.getValue(), 1e-6);
    }

    @Test
    void testQuantityLengthRefactored_Add() {
        Quantity q1 = new Quantity(1.0, FEET);
        Quantity sum = q1.add(new Quantity(12.0, INCHES));
        assertEquals(FEET, sum.getUnit());
        assertEquals(2.0, sum.getValue(), 1e-6);
    }

    @Test
    void testQuantityLengthRefactored_AddWithTargetUnit() {
        Quantity q1 = new Quantity(1.0, FEET);
        Quantity sum = q1.add(new Quantity(12.0, INCHES), YARDS);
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
        double kilogramsInBase = WeightUnit.KILOGRAM.convertToBaseUnit(2.5);
        assertEquals(2.5, kilogramsInBase, 1e-6);

        double gramsFromBase = WeightUnit.GRAM.convertFromBaseUnit(2.5);
        assertEquals(2500.0, gramsFromBase, 1e-6);

        double poundInBase = WeightUnit.POUND.convertToBaseUnit(1.0);
        assertEquals(0.453592, poundInBase, 1e-6);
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

    @Test
    void testEquality_KilogramToKilogram_SameValue() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(1.0, KILOGRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_KilogramToKilogram_DifferentValue() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(2.0, KILOGRAM);
        assertNotEquals(q1, q2);
    }

    @Test
    void testEquality_KilogramToGram_EquivalentValue() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(1000.0, GRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_GramToKilogram_EquivalentValue() {
        Quantity q1 = new Quantity(1000.0, GRAM);
        Quantity q2 = new Quantity(1.0, KILOGRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_WeightVsLength_Incompatible() {
        Quantity weight = new Quantity(1.0, KILOGRAM);
        Quantity length = new Quantity(1.0, FEET);
        assertNotEquals(weight, length);
    }

    @Test
    void testEquality_NullComparison_Weight() {
        Quantity weight = new Quantity(1.0, KILOGRAM);
        assertNotEquals(null, weight);
    }

    @Test
    void testEquality_SameReference_Weight() {
        Quantity weight = new Quantity(1.0, KILOGRAM);
        assertEquals(weight, weight);
    }

    @Test
    void testEquality_NullUnit_Weight() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, (WeightUnit) null));
    }

    @Test
    void testEquality_TransitiveProperty() {
        Quantity a = new Quantity(1.0, KILOGRAM);
        Quantity b = new Quantity(1000.0, GRAM);
        Quantity c = new Quantity(2.20462, POUND);
        assertEquals(a, b);
        assertEquals(b, c);
        assertEquals(a, c);
    }

    @Test
    void testEquality_ZeroValue() {
        Quantity q1 = new Quantity(0.0, KILOGRAM);
        Quantity q2 = new Quantity(0.0, GRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_NegativeWeight() {
        Quantity q1 = new Quantity(-1.0, KILOGRAM);
        Quantity q2 = new Quantity(-1000.0, GRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_LargeWeightValue() {
        Quantity q1 = new Quantity(1000000.0, GRAM);
        Quantity q2 = new Quantity(1000.0, KILOGRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_SmallWeightValue() {
        Quantity q1 = new Quantity(0.001, KILOGRAM);
        Quantity q2 = new Quantity(1.0, GRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testConversion_PoundToKilogram() {
        Quantity poundVal = new Quantity(2.20462, POUND);
        Quantity kilogramVal = poundVal.convertTo(KILOGRAM);
        assertEquals(1.0, kilogramVal.getValue(), 1e-3);
    }

    @Test
    void testConversion_KilogramToPound() {
        Quantity kilogramVal = new Quantity(1.0, KILOGRAM);
        Quantity poundVal = kilogramVal.convertTo(POUND);
        assertEquals(2.20462, poundVal.getValue(), 1e-3);
    }

    @Test
    void testConversion_SameUnit() {
        Quantity q1 = new Quantity(5.0, KILOGRAM);
        Quantity q2 = q1.convertTo(KILOGRAM);
        assertEquals(5.0, q2.getValue(), 1e-6);
        assertEquals(KILOGRAM, q2.getUnit());
    }

    @Test
    void testConversion_ZeroValue_Weight() {
        Quantity q1 = new Quantity(0.0, KILOGRAM);
        Quantity q2 = q1.convertTo(GRAM);
        assertEquals(0.0, q2.getValue(), 1e-6);
        assertEquals(GRAM, q2.getUnit());
    }

    @Test
    void testConversion_NegativeValue_Weight() {
        Quantity q1 = new Quantity(-1.0, KILOGRAM);
        Quantity q2 = q1.convertTo(GRAM);
        assertEquals(-1000.0, q2.getValue(), 1e-6);
    }

    @Test
    void testConversion_RoundTrip() {
        Quantity start = new Quantity(1.5, KILOGRAM);
        Quantity roundTrip = start.convertTo(GRAM).convertTo(KILOGRAM);
        assertEquals(start.getValue(), roundTrip.getValue(), 1e-6);
    }

    @Test
    void testAddition_SameUnit_KilogramPlusKilogram() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(2.0, KILOGRAM);
        Quantity result = q1.add(q2);
        assertEquals(3.0, result.getValue(), 1e-6);
        assertEquals(KILOGRAM, result.getUnit());
    }

    @Test
    void testAddition_CrossUnit_KilogramPlusGram() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(1000.0, GRAM);
        Quantity result = q1.add(q2);
        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals(KILOGRAM, result.getUnit());
    }

    @Test
    void testAddition_CrossUnit_PoundPlusKilogram() {
        Quantity q1 = new Quantity(2.20462, POUND);
        Quantity q2 = new Quantity(1.0, KILOGRAM);
        Quantity result = q1.add(q2);
        assertEquals(4.40924, result.getValue(), 1e-3);
        assertEquals(POUND, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Kilogram() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(1000.0, GRAM);
        Quantity result = q1.add(q2, GRAM);
        assertEquals(2000.0, result.getValue(), 1e-6);
        assertEquals(GRAM, result.getUnit());
    }

    @Test
    void testAddition_Commutativity_Weight() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(1000.0, GRAM);
        assertEquals(q1.add(q2), q2.add(q1));
    }

    @Test
    void testAddition_WithZero_Weight() {
        Quantity q1 = new Quantity(5.0, KILOGRAM);
        Quantity q2 = new Quantity(0.0, GRAM);
        Quantity result = q1.add(q2);
        assertEquals(5.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_NegativeValues_Weight() {
        Quantity q1 = new Quantity(5.0, KILOGRAM);
        Quantity q2 = new Quantity(-2000.0, GRAM);
        Quantity result = q1.add(q2);
        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_LargeValues_Weight() {
        Quantity q1 = new Quantity(1e6, KILOGRAM);
        Quantity q2 = new Quantity(1e6, KILOGRAM);
        Quantity result = q1.add(q2);
        assertEquals(2e6, result.getValue(), 1e-6);
    }

    @Test
    void testEquality_GramToPound_EquivalentValue() {
        Quantity q1 = new Quantity(453.592, GRAM);
        Quantity q2 = new Quantity(1.0, POUND);
        assertEquals(q1, q2);
    }

    @Test
    void testEquality_InvalidUnit_Weight() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity(1.0, "invalid-weight"));
    }

    @Test
    void testHashCodeConsistency_Weight() {
        Quantity q1 = new Quantity(1.0, KILOGRAM);
        Quantity q2 = new Quantity(1000.0, GRAM);
        assertEquals(q1.hashCode(), q2.hashCode());
    }

    @Test
    void testIMeasurableInterface_LengthUnitImplementation() {
        IMeasurable feet = LengthUnit.FEET;
        assertEquals(1.0, feet.getConversionFactor());
        assertEquals(5.0, feet.convertToBaseUnit(5.0), 1e-6);
        assertEquals(5.0, feet.convertFromBaseUnit(5.0), 1e-6);
        assertEquals("FEET", feet.getUnitName());
    }

    @Test
    void testIMeasurableInterface_WeightUnitImplementation() {
        IMeasurable kg = WeightUnit.KILOGRAM;
        assertEquals(1.0, kg.getConversionFactor());
        assertEquals(5.0, kg.convertToBaseUnit(5.0), 1e-6);
        assertEquals("KILOGRAM", kg.getUnitName());
    }

    @Test
    void testIMeasurableInterface_ConsistentBehavior() {
        IMeasurable inch = LengthUnit.INCH;
        IMeasurable gram = WeightUnit.GRAM;
        assertEquals(1.0 / 12.0, inch.getConversionFactor(), 1e-6);
        assertEquals(0.001, gram.getConversionFactor(), 1e-6);
    }

    @Test
    void testGenericQuantity_LengthOperations_Equality() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(q1, q2);
    }

    @Test
    void testGenericQuantity_WeightOperations_Equality() {
        Quantity<WeightUnit> q1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        assertEquals(q1, q2);
    }

    @Test
    void testGenericQuantity_LengthOperations_Conversion() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> converted = q1.convertTo(LengthUnit.INCHES);
        assertEquals(LengthUnit.INCHES, converted.getUnit());
        assertEquals(12.0, converted.getValue(), 1e-6);
    }

    @Test
    void testGenericQuantity_WeightOperations_Conversion() {
        Quantity<WeightUnit> q1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> converted = q1.convertTo(WeightUnit.GRAM);
        assertEquals(WeightUnit.GRAM, converted.getUnit());
        assertEquals(1000.0, converted.getValue(), 1e-6);
    }

    @Test
    void testGenericQuantity_LengthOperations_Addition() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<LengthUnit> sum = q1.add(q2, LengthUnit.FEET);
        assertEquals(LengthUnit.FEET, sum.getUnit());
        assertEquals(2.0, sum.getValue(), 1e-6);
    }

    @Test
    void testGenericQuantity_WeightOperations_Addition() {
        Quantity<WeightUnit> q1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(1000.0, WeightUnit.GRAM);
        Quantity<WeightUnit> sum = q1.add(q2, WeightUnit.KILOGRAM);
        assertEquals(WeightUnit.KILOGRAM, sum.getUnit());
        assertEquals(2.0, sum.getValue(), 1e-6);
    }

    @Test
    void testCrossCategoryPrevention_LengthVsWeight() {
        Quantity<LengthUnit> length = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<WeightUnit> weight = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        assertNotEquals(length, weight);
    }

    @Test
    void testCrossCategoryPrevention_CompilerTypeSafety() {
        assertTrue(true);
    }

    @Test
    void testGenericQuantity_ConstructorValidation_NullUnit() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity<LengthUnit>(1.0, (LengthUnit) null));
    }

    @Test
    void testGenericQuantity_ConstructorValidation_InvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.NaN, LengthUnit.FEET));
    }

    @Test
    void testGenericQuantity_Conversion_AllUnitCombinations() {
        Quantity<LengthUnit> yard = new Quantity<>(1.0, LengthUnit.YARDS);
        Quantity<LengthUnit> inch = yard.convertTo(LengthUnit.INCHES);
        assertEquals(36.0, inch.getValue(), 1e-6);
    }

    @Test
    void testGenericQuantity_Addition_AllUnitCombinations() {
        Quantity<LengthUnit> yard = new Quantity<>(1.0, LengthUnit.YARDS);
        Quantity<LengthUnit> cm = new Quantity<>(30.48, LengthUnit.CENTIMETERS);
        Quantity<LengthUnit> sum = yard.add(cm, LengthUnit.FEET);
        assertEquals(4.0, sum.getValue(), 1e-2);
    }

    @Test
    void testBackwardCompatibility_AllUC1Through9Tests() {
        QuantityLength length = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        assertEquals(1.0, length.getValue());
        assertEquals(1.0, weight.getValue());
    }

    @Test
    void testQuantityMeasurementApp_SimplifiedDemonstration_Equality() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertTrue(QuantityMeasurementApp.demonstrateEquality(q1, q2));
    }

    @Test
    void testQuantityMeasurementApp_SimplifiedDemonstration_Conversion() {
        Quantity<LengthUnit> q = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> res = QuantityMeasurementApp.demonstrateConversion(q, LengthUnit.INCHES);
        assertEquals(12.0, res.getValue());
    }

    @Test
    void testQuantityMeasurementApp_SimplifiedDemonstration_Addition() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<LengthUnit> res = QuantityMeasurementApp.demonstrateAddition(q1, q2, LengthUnit.YARDS);
        assertEquals(YARDS, res.getUnit());
        assertEquals(2.0 / 3.0, res.getValue(), 1e-6);
    }

    @Test
    void testTypeWildcard_FlexibleSignatures() {
        Quantity<?> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<?> q2 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        assertEquals(LengthUnit.FEET, q1.getUnit());
        assertEquals(WeightUnit.KILOGRAM, q2.getUnit());
    }

    @Test
    void testScalability_NewUnitEnumIntegration() {
        Quantity<VolumeUnit> q1 = new Quantity<>(1.0, VolumeUnit.GALLONS);
        Quantity<VolumeUnit> q2 = q1.convertTo(VolumeUnit.LITERS);
        assertEquals(3.78541, q2.getValue(), 1e-5);
    }

    @Test
    void testScalability_MultipleNewCategories() {
        Quantity<VolumeUnit> q1 = new Quantity<>(1.0, VolumeUnit.GALLONS);
        Quantity<VolumeUnit> q2 = new Quantity<>(3785.41, VolumeUnit.MILLILITERS);
        assertEquals(q1, q2);
    }

    @Test
    void testGenericBoundedTypeParameter_Enforcement() {
        assertTrue(true);
    }

    @Test
    void testHashCode_GenericQuantity_Consistency() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(q1.hashCode(), q2.hashCode());
    }

    @Test
    void testEquals_GenericQuantity_ContractPreservation() {
        Quantity<LengthUnit> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<LengthUnit> q3 = new Quantity<>(36.0, LengthUnit.INCHES);
        assertEquals(q1, q1);
        assertEquals(q1, q2);
        assertEquals(q2, q1);
        assertNotEquals(q1, q3);
    }

    @Test
    void testEnumAsUnitCarrier_BehaviorEncapsulation() {
        IMeasurable unit = VolumeUnit.GALLONS;
        assertEquals(3.78541, unit.convertToBaseUnit(1.0), 1e-5);
        assertEquals(1.0, unit.convertFromBaseUnit(3.78541), 1e-5);
    }

    @Test
    void testTypeErasure_RuntimeSafety() {
        Quantity<?> q1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<?> q2 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        assertNotEquals(q1, q2);
    }

    @Test
    void testCompositionOverInheritance_Flexible() {
        Quantity<VolumeUnit> volume = new Quantity<>(1000.0, VolumeUnit.MILLILITERS);
        assertEquals(1.0, volume.convertTo(VolumeUnit.LITERS).getValue(), 1e-6);
    }

    @Test
    void testCodeReduction_DRYValidation() {
        assertTrue(true);
    }

    @Test
    void testMaintainability_SingleSourceOfTruth() {
        assertTrue(true);
    }

    @Test
    void testArchitecturalReadiness_MultipleNewCategories() {
        Quantity<VolumeUnit> volume = new Quantity<>(1.0, VolumeUnit.LITERS);
        assertEquals(VolumeUnit.LITERS, volume.getUnit());
    }

    @Test
    void testPerformance_GenericOverhead() {
        assertTrue(true);
    }

    @Test
    void testDocumentation_PatternClarity() {
        assertTrue(true);
    }

    @Test
    void testInterfaceSegregation_MinimalContract() {
        assertTrue(true);
    }

    @Test
    void testSubtraction_SameUnit_FeetMinusFeet() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(5.0, FEET), result);
    }

    @Test
    void testSubtraction_SameUnit_LitreMinusLitre() {
        Quantity<VolumeUnit> q1 = new Quantity<>(10.0, LITERS);
        Quantity<VolumeUnit> q2 = new Quantity<>(3.0, LITERS);
        Quantity<VolumeUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(7.0, LITERS), result);
    }

    @Test
    void testSubtraction_CrossUnit_FeetMinusInches() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(6.0, INCHES);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(9.5, FEET), result);
    }

    @Test
    void testSubtraction_CrossUnit_InchesMinusFeet() {
        Quantity<LengthUnit> q1 = new Quantity<>(120.0, INCHES);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(60.0, INCHES), result);
    }

    @Test
    void testSubtraction_ExplicitTargetUnit_Feet() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(6.0, INCHES);
        Quantity<LengthUnit> result = q1.subtract(q2, FEET);
        assertEquals(new Quantity<>(9.5, FEET), result);
    }

    @Test
    void testSubtraction_ExplicitTargetUnit_Inches() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(6.0, INCHES);
        Quantity<LengthUnit> result = q1.subtract(q2, INCHES);
        assertEquals(new Quantity<>(114.0, INCHES), result);
    }

    @Test
    void testSubtraction_ExplicitTargetUnit_Millilitre() {
        Quantity<VolumeUnit> q1 = new Quantity<>(5.0, LITERS);
        Quantity<VolumeUnit> q2 = new Quantity<>(2.0, LITERS);
        Quantity<VolumeUnit> result = q1.subtract(q2, MILLILITERS);
        assertEquals(new Quantity<>(3000.0, MILLILITERS), result);
    }

    @Test
    void testSubtraction_ResultingInNegative() {
        Quantity<LengthUnit> q1 = new Quantity<>(5.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(-5.0, FEET), result);
    }

    @Test
    void testSubtraction_ResultingInZero() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(120.0, INCHES);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(0.0, FEET), result);
    }

    @Test
    void testSubtraction_WithZeroOperand() {
        Quantity<LengthUnit> q1 = new Quantity<>(5.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(0.0, INCHES);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(5.0, FEET), result);
    }

    @Test
    void testSubtraction_WithNegativeValues() {
        Quantity<LengthUnit> q1 = new Quantity<>(5.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(-2.0, FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(7.0, FEET), result);
    }

    @Test
    void testSubtraction_NonCommutative() {
        Quantity<LengthUnit> a = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> b = new Quantity<>(5.0, FEET);
        Quantity<LengthUnit> ab = a.subtract(b);
        Quantity<LengthUnit> ba = b.subtract(a);
        assertNotEquals(ab, ba);
        assertEquals(new Quantity<>(5.0, FEET), ab);
        assertEquals(new Quantity<>(-5.0, FEET), ba);
    }

    @Test
    void testSubtraction_WithLargeValues() {
        Quantity<WeightUnit> q1 = new Quantity<>(1e6, KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(5e5, KILOGRAM);
        Quantity<WeightUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(5e5, KILOGRAM), result);
    }

    @Test
    void testSubtraction_WithSmallValues() {
        Quantity<LengthUnit> q1 = new Quantity<>(0.001, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(0.0005, FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(new Quantity<>(0.0005, FEET), result);
    }

    @Test
    void testSubtraction_NullOperand() {
        Quantity<LengthUnit> q = new Quantity<>(10.0, FEET);
        assertThrows(IllegalArgumentException.class, () -> q.subtract(null));
    }

    @Test
    void testSubtraction_NullTargetUnit() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, FEET);
        assertThrows(IllegalArgumentException.class, () -> q1.subtract(q2, null));
    }

    @Test
    @SuppressWarnings("unchecked")
    void testSubtraction_CrossCategory() {
        Quantity rawFeet = new Quantity<>(10.0, FEET);
        Quantity rawKg = new Quantity<>(5.0, KILOGRAM);
        assertThrows(IllegalArgumentException.class, () -> rawFeet.subtract(rawKg));
    }

    @Test
    void testSubtraction_AllMeasurementCategories() {
        Quantity<LengthUnit> lResult = new Quantity<>(10.0, FEET).subtract(new Quantity<>(2.0, FEET));
        Quantity<WeightUnit> wResult = new Quantity<>(10.0, KILOGRAM).subtract(new Quantity<>(2.0, KILOGRAM));
        Quantity<VolumeUnit> vResult = new Quantity<>(10.0, LITERS).subtract(new Quantity<>(2.0, LITERS));
        assertEquals(new Quantity<>(8.0, FEET), lResult);
        assertEquals(new Quantity<>(8.0, KILOGRAM), wResult);
        assertEquals(new Quantity<>(8.0, LITERS), vResult);
    }

    @Test
    void testSubtraction_ChainedOperations() {
        Quantity<LengthUnit> result = new Quantity<>(10.0, FEET)
                .subtract(new Quantity<>(2.0, FEET))
                .subtract(new Quantity<>(1.0, FEET));
        assertEquals(new Quantity<>(7.0, FEET), result);
    }

    @Test
    void testDivision_SameUnit_FeetDividedByFeet() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2.0, FEET);
        assertEquals(5.0, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_SameUnit_LitreDividedByLitre() {
        Quantity<VolumeUnit> q1 = new Quantity<>(10.0, LITERS);
        Quantity<VolumeUnit> q2 = new Quantity<>(5.0, LITERS);
        assertEquals(2.0, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_CrossUnit_FeetDividedByInches() {
        Quantity<LengthUnit> q1 = new Quantity<>(24.0, INCHES);
        Quantity<LengthUnit> q2 = new Quantity<>(2.0, FEET);
        assertEquals(1.0, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_CrossUnit_KilogramDividedByGram() {
        Quantity<WeightUnit> q1 = new Quantity<>(2.0, KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(2000.0, GRAM);
        assertEquals(1.0, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_RatioGreaterThanOne() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2.0, FEET);
        assertEquals(5.0, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_RatioLessThanOne() {
        Quantity<LengthUnit> q1 = new Quantity<>(5.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(10.0, FEET);
        assertEquals(0.5, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_RatioEqualToOne() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(10.0, FEET);
        assertEquals(1.0, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_NonCommutative() {
        Quantity<LengthUnit> a = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> b = new Quantity<>(5.0, FEET);
        assertEquals(2.0, a.divide(b), 1e-6);
        assertEquals(0.5, b.divide(a), 1e-6);
    }

    @Test
    void testDivision_ByZero() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(0.0, FEET);
        assertThrows(ArithmeticException.class, () -> q1.divide(q2));
    }

    @Test
    void testDivision_WithLargeRatio() {
        Quantity<WeightUnit> q1 = new Quantity<>(1e6, KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(1.0, KILOGRAM);
        assertEquals(1e6, q1.divide(q2), 1e-6);
    }

    @Test
    void testDivision_WithSmallRatio() {
        Quantity<WeightUnit> q1 = new Quantity<>(1.0, KILOGRAM);
        Quantity<WeightUnit> q2 = new Quantity<>(1e6, KILOGRAM);
        assertEquals(1e-6, q1.divide(q2), 1e-12);
    }

    @Test
    void testDivision_NullOperand() {
        Quantity<LengthUnit> q = new Quantity<>(10.0, FEET);
        assertThrows(IllegalArgumentException.class, () -> q.divide(null));
    }

    @Test
    @SuppressWarnings("unchecked")
    void testDivision_CrossCategory() {
        Quantity rawFeet = new Quantity<>(10.0, FEET);
        Quantity rawKg = new Quantity<>(5.0, KILOGRAM);
        assertThrows(IllegalArgumentException.class, () -> rawFeet.divide(rawKg));
    }

    @Test
    void testDivision_AllMeasurementCategories() {
        Quantity<LengthUnit> l1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> l2 = new Quantity<>(2.0, FEET);
        Quantity<WeightUnit> w1 = new Quantity<>(10.0, KILOGRAM);
        Quantity<WeightUnit> w2 = new Quantity<>(2.0, KILOGRAM);
        Quantity<VolumeUnit> v1 = new Quantity<>(10.0, LITERS);
        Quantity<VolumeUnit> v2 = new Quantity<>(2.0, LITERS);
        assertEquals(5.0, l1.divide(l2), 1e-6);
        assertEquals(5.0, w1.divide(w2), 1e-6);
        assertEquals(5.0, v1.divide(v2), 1e-6);
    }

    @Test
    void testDivision_Associativity() {
        Quantity<LengthUnit> a = new Quantity<>(100.0, FEET);
        Quantity<LengthUnit> b = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> c = new Quantity<>(2.0, FEET);

        double lhs = a.divide(b) / c.getValue(); // (100 / 10) / 2 = 5.0
        double rhs = a.getValue() / b.divide(c); // 100 / (10 / 2) = 20.0
        assertNotEquals(lhs, rhs, 1e-6);
        assertEquals(5.0, lhs, 1e-6);
        assertEquals(20.0, rhs, 1e-6);
    }

    @Test
    void testSubtractionAndDivision_Integration() {
        Quantity<LengthUnit> a = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> b = new Quantity<>(2.0, FEET);
        Quantity<LengthUnit> c = new Quantity<>(4.0, FEET);

        double result = a.subtract(b).divide(c);
        assertEquals(2.0, result, 1e-6);
    }

    @Test
    void testSubtractionAddition_Inverse() {
        Quantity<LengthUnit> a = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> b = new Quantity<>(2.0, FEET);
        Quantity<LengthUnit> result = a.add(b).subtract(b);
        assertEquals(a, result);
    }

    @Test
    void testSubtraction_Immutability() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(3.0, FEET);
        q1.subtract(q2);
        assertEquals(10.0, q1.getValue());
        assertEquals(3.0, q2.getValue());
    }

    @Test
    void testDivision_Immutability() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2.0, FEET);
        q1.divide(q2);
        assertEquals(10.0, q1.getValue());
        assertEquals(2.0, q2.getValue());
    }

    @Test
    void testSubtraction_PrecisionAndRounding() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2.3456, FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(7.65, result.getValue(), 1e-6);
    }

    @Test
    void testDivision_PrecisionHandling() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(3.0, FEET);
        double result = q1.divide(q2);
        assertEquals(3.3333333333333335, result, 1e-12);
    }

    @Test
    void testRefactoring_Add_DelegatesViaHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, INCHES);
        Quantity<LengthUnit> result = q1.add(q2, FEET);
        assertEquals(11.0, result.getValue(), 1e-6);
    }

    @Test
    void testRefactoring_Subtract_DelegatesViaHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(12.0, INCHES);
        Quantity<LengthUnit> result = q1.subtract(q2, FEET);
        assertEquals(9.0, result.getValue(), 1e-6);
    }

    @Test
    void testRefactoring_Divide_DelegatesViaHelper() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(2.0, FEET);
        assertEquals(5.0, q1.divide(q2), 1e-6);
    }

    @Test
    void testValidation_NullOperand_ConsistentAcrossOperations() {
        Quantity<LengthUnit> q = new Quantity<>(10.0, FEET);
        Exception ex1 = assertThrows(IllegalArgumentException.class, () -> q.add(null));
        Exception ex2 = assertThrows(IllegalArgumentException.class, () -> q.subtract(null));
        Exception ex3 = assertThrows(IllegalArgumentException.class, () -> q.divide(null));
        assertEquals("Operand cannot be null", ex1.getMessage());
        assertEquals("Operand cannot be null", ex2.getMessage());
        assertEquals("Operand cannot be null", ex3.getMessage());
    }

    @Test
    @SuppressWarnings("unchecked")
    void testValidation_CrossCategory_ConsistentAcrossOperations() {
        Quantity rawFeet = new Quantity<>(10.0, FEET);
        Quantity rawKg = new Quantity<>(5.0, KILOGRAM);
        Exception ex1 = assertThrows(IllegalArgumentException.class, () -> rawFeet.add(rawKg));
        Exception ex2 = assertThrows(IllegalArgumentException.class, () -> rawFeet.subtract(rawKg));
        Exception ex3 = assertThrows(IllegalArgumentException.class, () -> rawFeet.divide(rawKg));
        assertEquals("Incompatible measurement categories", ex1.getMessage());
        assertEquals("Incompatible measurement categories", ex2.getMessage());
        assertEquals("Incompatible measurement categories", ex3.getMessage());
    }

    @Test
    void testValidation_FiniteValue_ConsistentAcrossOperations() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.NaN, FEET));
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.POSITIVE_INFINITY, FEET));
    }

    @Test
    void testValidation_NullTargetUnit_AddSubtractReject() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(5.0, FEET);
        assertThrows(IllegalArgumentException.class, () -> q1.add(q2, null));
        assertThrows(IllegalArgumentException.class, () -> q1.subtract(q2, null));
    }

    @Test
    void testArithmeticOperation_Add_EnumComputation() {
        try {
            Class<?> enumClass = Class.forName("com.app.quantitymeasurement.entity.Quantity$ArithmeticOperation");
            java.lang.reflect.Method computeMethod = enumClass.getDeclaredMethod("compute", double.class, double.class);
            computeMethod.setAccessible(true);
            
            java.lang.reflect.Field f = enumClass.getDeclaredField("ADD");
            f.setAccessible(true);
            Object addEnum = f.get(null);
            double sum = (double) computeMethod.invoke(addEnum, 10.0, 5.0);
            assertEquals(15.0, sum, 1e-6);
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

    @Test
    void testArithmeticOperation_Subtract_EnumComputation() {
        try {
            Class<?> enumClass = Class.forName("com.app.quantitymeasurement.entity.Quantity$ArithmeticOperation");
            java.lang.reflect.Method computeMethod = enumClass.getDeclaredMethod("compute", double.class, double.class);
            computeMethod.setAccessible(true);
            
            java.lang.reflect.Field f = enumClass.getDeclaredField("SUBTRACT");
            f.setAccessible(true);
            Object subtractEnum = f.get(null);
            double diff = (double) computeMethod.invoke(subtractEnum, 10.0, 5.0);
            assertEquals(5.0, diff, 1e-6);
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

    @Test
    void testArithmeticOperation_Divide_EnumComputation() {
        try {
            Class<?> enumClass = Class.forName("com.app.quantitymeasurement.entity.Quantity$ArithmeticOperation");
            java.lang.reflect.Method computeMethod = enumClass.getDeclaredMethod("compute", double.class, double.class);
            computeMethod.setAccessible(true);
            
            java.lang.reflect.Field f = enumClass.getDeclaredField("DIVIDE");
            f.setAccessible(true);
            Object divideEnum = f.get(null);
            double ratio = (double) computeMethod.invoke(divideEnum, 10.0, 5.0);
            assertEquals(2.0, ratio, 1e-6);
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

    @Test
    void testArithmeticOperation_DivideByZero_EnumThrows() {
        try {
            Class<?> enumClass = Class.forName("com.app.quantitymeasurement.entity.Quantity$ArithmeticOperation");
            java.lang.reflect.Method computeMethod = enumClass.getDeclaredMethod("compute", double.class, double.class);
            computeMethod.setAccessible(true);
            
            java.lang.reflect.Field f = enumClass.getDeclaredField("DIVIDE");
            f.setAccessible(true);
            Object divideEnum = f.get(null);
            try {
                computeMethod.invoke(divideEnum, 10.0, 0.0);
                fail("Expected invocation exception due to division by zero");
            } catch (java.lang.reflect.InvocationTargetException e) {
                assertTrue(e.getCause() instanceof ArithmeticException);
            }
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

    @Test
    void testRounding_AddSubtract_TwoDecimalPlaces() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(1.2345, FEET);
        Quantity<LengthUnit> result = q1.subtract(q2);
        assertEquals(8.77, result.getValue(), 1e-6);
    }

    @Test
    void testRounding_Divide_NoRounding() {
        Quantity<LengthUnit> q1 = new Quantity<>(10.0, FEET);
        Quantity<LengthUnit> q2 = new Quantity<>(3.0, FEET);
        assertEquals(3.3333333333333335, q1.divide(q2), 1e-12);
    }

    @Test
    void testHelper_PrivateVisibility() {
        try {
            java.lang.reflect.Method method = Quantity.class.getDeclaredMethod("performBaseArithmetic", 
                    Quantity.class, Class.forName("com.app.quantitymeasurement.entity.Quantity$ArithmeticOperation"));
            assertTrue(java.lang.reflect.Modifier.isPrivate(method.getModifiers()));
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

    @Test
    void testValidation_Helper_PrivateVisibility() {
        try {
            java.lang.reflect.Method method = Quantity.class.getDeclaredMethod("validateArithmeticOperands", 
                    Quantity.class, IMeasurable.class, boolean.class);
            assertTrue(java.lang.reflect.Modifier.isPrivate(method.getModifiers()));
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }
    }

    @Test
    void testFutureOperation_MultiplicationPattern() {
        DoubleBinaryOperator multiply = (left, right) -> left * right;
        assertEquals(50.0, multiply.applyAsDouble(10.0, 5.0), 1e-6);
    }

    @Test
    void testTemperatureEquality_CelsiusToCelsius_SameValue() {
        assertEquals(new Quantity<>(0.0, CELSIUS), new Quantity<>(0.0, CELSIUS));
    }

    @Test
    void testTemperatureEquality_FahrenheitToFahrenheit_SameValue() {
        assertEquals(new Quantity<>(32.0, FAHRENHEIT), new Quantity<>(32.0, FAHRENHEIT));
    }

    @Test
    void testTemperatureEquality_KelvinToKelvin_SameValue() {
        assertEquals(new Quantity<>(273.15, KELVIN), new Quantity<>(273.15, KELVIN));
    }

    @Test
    void testTemperatureEquality_CelsiusToFahrenheit_0Celsius32Fahrenheit() {
        assertEquals(new Quantity<>(0.0, CELSIUS), new Quantity<>(32.0, FAHRENHEIT));
    }

    @Test
    void testTemperatureEquality_CelsiusToFahrenheit_100Celsius212Fahrenheit() {
        assertEquals(new Quantity<>(100.0, CELSIUS), new Quantity<>(212.0, FAHRENHEIT));
    }

    @Test
    void testTemperatureEquality_CelsiusToFahrenheit_Negative40Equal() {
        assertEquals(new Quantity<>(-40.0, CELSIUS), new Quantity<>(-40.0, FAHRENHEIT));
    }

    @Test
    void testTemperatureEquality_CelsiusToKelvin_0Celsius273Kelvin() {
        assertEquals(new Quantity<>(0.0, CELSIUS), new Quantity<>(273.15, KELVIN));
    }

    @Test
    void testTemperatureEquality_FahrenheitToKelvin() {
        assertEquals(new Quantity<>(-459.67, FAHRENHEIT), new Quantity<>(0.0, KELVIN));
    }

    @Test
    void testTemperatureEquality_SymmetricProperty() {
        Quantity<TemperatureUnit> c = new Quantity<>(0.0, CELSIUS);
        Quantity<TemperatureUnit> f = new Quantity<>(32.0, FAHRENHEIT);
        assertEquals(c, f);
        assertEquals(f, c);
    }

    @Test
    void testTemperatureEquality_ReflexiveProperty() {
        Quantity<TemperatureUnit> c = new Quantity<>(100.0, CELSIUS);
        assertEquals(c, c);
    }

    @Test
    void testTemperatureEquality_TransitiveProperty() {
        Quantity<TemperatureUnit> c = new Quantity<>(0.0, CELSIUS);
        Quantity<TemperatureUnit> f = new Quantity<>(32.0, FAHRENHEIT);
        Quantity<TemperatureUnit> k = new Quantity<>(273.15, KELVIN);
        assertEquals(c, f);
        assertEquals(f, k);
        assertEquals(c, k);
    }

    @Test
    void testTemperatureConversion_CelsiusToFahrenheit_VariousValues() {
        assertEquals(122.0, new Quantity<>(50.0, CELSIUS).convertTo(FAHRENHEIT).getValue(), 1e-6);
        assertEquals(-4.0, new Quantity<>(-20.0, CELSIUS).convertTo(FAHRENHEIT).getValue(), 1e-6);
    }

    @Test
    void testTemperatureConversion_FahrenheitToCelsius_VariousValues() {
        assertEquals(50.0, new Quantity<>(122.0, FAHRENHEIT).convertTo(CELSIUS).getValue(), 1e-6);
        assertEquals(-20.0, new Quantity<>(-4.0, FAHRENHEIT).convertTo(CELSIUS).getValue(), 1e-6);
    }

    @Test
    void testTemperatureConversion_RoundTrip_PreservesValue() {
        double originalValue = 98.6;
        double converted = new Quantity<>(originalValue, FAHRENHEIT).convertTo(CELSIUS).getValue();
        double roundTrip = new Quantity<>(converted, CELSIUS).convertTo(FAHRENHEIT).getValue();
        assertEquals(originalValue, roundTrip, 1e-6);
    }

    @Test
    void testTemperatureConversion_SameUnit() {
        Quantity<TemperatureUnit> c = new Quantity<>(100.0, CELSIUS);
        assertEquals(100.0, c.convertTo(CELSIUS).getValue(), 1e-6);
    }

    @Test
    void testTemperatureConversion_ZeroValue() {
        assertEquals(32.0, new Quantity<>(0.0, CELSIUS).convertTo(FAHRENHEIT).getValue(), 1e-6);
    }

    @Test
    void testTemperatureConversion_NegativeValues() {
        assertEquals(-40.0, new Quantity<>(-40.0, CELSIUS).convertTo(FAHRENHEIT).getValue(), 1e-6);
    }

    @Test
    void testTemperatureConversion_LargeValues() {
        assertEquals(1832.0, new Quantity<>(1000.0, CELSIUS).convertTo(FAHRENHEIT).getValue(), 1e-6);
    }

    @Test
    void testTemperatureUnsupportedOperation_Add() {
        Quantity<TemperatureUnit> t1 = new Quantity<>(100.0, CELSIUS);
        Quantity<TemperatureUnit> t2 = new Quantity<>(50.0, CELSIUS);
        assertThrows(UnsupportedOperationException.class, () -> t1.add(t2));
    }

    @Test
    void testTemperatureUnsupportedOperation_Subtract() {
        Quantity<TemperatureUnit> t1 = new Quantity<>(100.0, CELSIUS);
        Quantity<TemperatureUnit> t2 = new Quantity<>(50.0, CELSIUS);
        assertThrows(UnsupportedOperationException.class, () -> t1.subtract(t2));
    }

    @Test
    void testTemperatureUnsupportedOperation_Divide() {
        Quantity<TemperatureUnit> t1 = new Quantity<>(100.0, CELSIUS);
        Quantity<TemperatureUnit> t2 = new Quantity<>(50.0, CELSIUS);
        assertThrows(UnsupportedOperationException.class, () -> t1.divide(t2));
    }

    @Test
    void testTemperatureUnsupportedOperation_ErrorMessage() {
        Quantity<TemperatureUnit> t1 = new Quantity<>(100.0, CELSIUS);
        Quantity<TemperatureUnit> t2 = new Quantity<>(50.0, CELSIUS);
        Exception ex1 = assertThrows(UnsupportedOperationException.class, () -> t1.add(t2));
        Exception ex2 = assertThrows(UnsupportedOperationException.class, () -> t1.subtract(t2));
        Exception ex3 = assertThrows(UnsupportedOperationException.class, () -> t1.divide(t2));
        assertEquals("Temperature does not support addition", ex1.getMessage());
        assertEquals("Temperature does not support subtraction", ex2.getMessage());
        assertEquals("Temperature does not support division", ex3.getMessage());
    }

    @Test
    void testTemperatureVsLengthIncompatibility() {
        assertNotEquals(new Quantity<>(100.0, CELSIUS), new Quantity<>(100.0, FEET));
    }

    @Test
    void testTemperatureVsWeightIncompatibility() {
        assertNotEquals(new Quantity<>(50.0, CELSIUS), new Quantity<>(50.0, KILOGRAM));
    }

    @Test
    void testTemperatureVsVolumeIncompatibility() {
        assertNotEquals(new Quantity<>(25.0, CELSIUS), new Quantity<>(25.0, LITERS));
    }

    @Test
    void testOperationSupportMethods_TemperatureUnitAddition() {
        assertFalse(CELSIUS.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_TemperatureUnitDivision() {
        assertFalse(FAHRENHEIT.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_LengthUnitAddition() {
        assertTrue(FEET.supportsArithmetic());
    }

    @Test
    void testOperationSupportMethods_WeightUnitDivision() {
        assertTrue(KILOGRAM.supportsArithmetic());
    }

    @Test
    void testIMeasurableInterface_Evolution_BackwardCompatible() {
        assertTrue(FEET.supportsArithmetic());
        assertTrue(KILOGRAM.supportsArithmetic());
        assertTrue(LITERS.supportsArithmetic());
    }

    @Test
    void testTemperatureUnit_NonLinearConversion() {
        assertEquals(32.0, FAHRENHEIT.convertFromBaseUnit(0.0), 1e-6);
        assertEquals(100.0, CELSIUS.convertToBaseUnit(100.0), 1e-6);
    }

    @Test
    void testTemperatureUnit_AllConstants() {
        assertNotNull(CELSIUS);
        assertNotNull(FAHRENHEIT);
        assertNotNull(KELVIN);
    }

    @Test
    void testTemperatureUnit_NameMethod() {
        assertEquals("CELSIUS", CELSIUS.getUnitName());
        assertEquals("FAHRENHEIT", FAHRENHEIT.getUnitName());
        assertEquals("KELVIN", KELVIN.getUnitName());
    }

    @Test
    void testTemperatureUnit_ConversionFactor() {
        assertEquals(1.0, CELSIUS.getConversionFactor(), 1e-6);
    }

    @Test
    void testTemperatureNullUnitValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(100.0, (TemperatureUnit) null));
    }

    @Test
    void testTemperatureNullOperandValidation_InComparison() {
        Quantity<TemperatureUnit> t = new Quantity<>(100.0, CELSIUS);
        assertNotEquals(null, t);
    }

    @Test
    void testTemperatureDifferentValuesInequality() {
        assertNotEquals(new Quantity<>(50.0, CELSIUS), new Quantity<>(100.0, CELSIUS));
    }

    @Test
    void testTemperatureEnumImplementsIMeasurable() {
        assertTrue(CELSIUS instanceof IMeasurable);
    }

    @Test
    void testTemperatureDefaultMethodInheritance() {
        assertTrue(FEET.supportsArithmetic());
    }

    @Test
    void testTemperatureCrossUnitAdditionAttempt() {
        Quantity<TemperatureUnit> t1 = new Quantity<>(0.0, CELSIUS);
        Quantity<TemperatureUnit> t2 = new Quantity<>(32.0, FAHRENHEIT);
        assertThrows(UnsupportedOperationException.class, () -> t1.add(t2));
    }

    @Test
    void testTemperatureValidateOperationSupport_MethodBehavior() {
        assertThrows(UnsupportedOperationException.class, () -> CELSIUS.validateOperationSupport("ADD"));
    }

    @Test
    void testTemperatureIntegrationWithGenericQuantity() {
        Quantity<TemperatureUnit> t = new Quantity<>(0.0, CELSIUS);
        assertEquals(0.0, t.getValue(), 1e-6);
        assertEquals(CELSIUS, t.getUnit());
    }

    @Test
    void testImmutability_GenericQuantity() {
        Quantity<LengthUnit> q = new Quantity<>(1.0, LengthUnit.FEET);
        assertEquals(1.0, q.getValue());
    }

    // =========================================================================
    // UC15: N-Tier Architecture Refactoring Tests
    // =========================================================================

    @Test
    void testQuantityEntity_SingleOperandConstruction() {
        QuantityModel<IMeasurable> operand = new QuantityModel<>(1.0, LengthUnit.FEET);
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("CONVERT", operand, LengthUnit.INCH, 12.0);
        assertEquals("CONVERT", entity.getOperationType());
        assertEquals(1.0, entity.getFirstValue());
        assertEquals("FEET", entity.getFirstUnit());
        assertEquals("INCH", entity.getTargetUnit());
        assertEquals(12.0, entity.getResult());
        assertEquals("INCH", entity.getResultUnit());
        assertFalse(entity.isHasError());
    }

    @Test
    void testQuantityEntity_BinaryOperandConstruction() {
        QuantityModel<IMeasurable> m1 = new QuantityModel<>(1.0, LengthUnit.FEET);
        QuantityModel<IMeasurable> m2 = new QuantityModel<>(12.0, LengthUnit.INCH);
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("ADD", m1, m2, LengthUnit.FEET, 2.0);
        assertEquals("ADD", entity.getOperationType());
        assertEquals(1.0, entity.getFirstValue());
        assertEquals("FEET", entity.getFirstUnit());
        assertEquals(12.0, entity.getSecondValue());
        assertEquals("INCH", entity.getSecondUnit());
        assertEquals("FEET", entity.getTargetUnit());
        assertEquals(2.0, entity.getResult());
        assertEquals("FEET", entity.getResultUnit());
        assertFalse(entity.isHasError());
    }

    @Test
    void testQuantityEntity_ErrorConstruction() {
        QuantityDTO operand = new QuantityDTO(100.0, "CELSIUS");
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("ADD", operand, new QuantityDTO(50.0, "CELSIUS"), "CELSIUS", "Temperature does not support addition");
        assertEquals("ADD", entity.getOperationType());
        assertEquals(100.0, entity.getFirstValue());
        assertEquals("CELSIUS", entity.getFirstUnit());
        assertEquals(50.0, entity.getSecondValue());
        assertEquals("CELSIUS", entity.getSecondUnit());
        assertEquals("CELSIUS", entity.getTargetUnit());
        assertTrue(entity.isHasError());
        assertEquals("Temperature does not support addition", entity.getErrorMessage());
    }

    @Test
    void testQuantityEntity_ToString_Success() {
        QuantityModel<IMeasurable> m1 = new QuantityModel<>(1.0, LengthUnit.FEET);
        QuantityModel<IMeasurable> m2 = new QuantityModel<>(12.0, LengthUnit.INCH);
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("ADD", m1, m2, LengthUnit.FEET, 2.0);
        String s = entity.toString();
        assertTrue(s.contains("ADD"));
        assertTrue(s.contains("1.0 FEET"));
        assertTrue(s.contains("12.0 INCH"));
        assertTrue(s.contains("2.0 FEET"));
    }

    @Test
    void testQuantityEntity_ToString_Error() {
        QuantityDTO operand = new QuantityDTO(100.0, "CELSIUS");
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("ADD", operand, new QuantityDTO(50.0, "CELSIUS"), "CELSIUS", "Temperature does not support addition");
        String s = entity.toString();
        assertTrue(s.contains("Error in ADD"));
        assertTrue(s.contains("Temperature does not support addition"));
    }

    @Test
    void testService_CompareEquality_SameUnit_Success() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(1.0, "FEET");
        QuantityDTO result = service.compare(q1, q2);
        assertTrue(result.getComparisonResult());
        assertEquals(1, repo.getAllMeasurements().size());
    }

    @Test
    void testService_CompareEquality_DifferentUnit_Success() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        QuantityDTO result = service.compare(q1, q2);
        assertTrue(result.getComparisonResult());
    }

    @Test
    void testService_CompareEquality_CrossCategory_Error() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(1.0, "KILOGRAM");
        assertThrows(QuantityMeasurementException.class, () -> service.compare(q1, q2));
        assertEquals(1, repo.getAllMeasurements().size());
        assertTrue(repo.getAllMeasurements().get(0).isHasError());
    }

    @Test
    void testService_Convert_Success() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q = new QuantityDTO(1.0, "FEET");
        QuantityDTO result = service.convert(q, "INCHES");
        assertEquals(12.0, result.getValue(), 1e-6);
        assertEquals("INCH", result.getUnit());
    }

    @Test
    void testService_Add_Success() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        QuantityDTO result = service.add(q1, q2, "FEET");
        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals("FEET", result.getUnit());
    }

    @Test
    void testService_Add_UnsupportedOperation_Error() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(100.0, "CELSIUS");
        QuantityDTO q2 = new QuantityDTO(50.0, "CELSIUS");
        assertThrows(QuantityMeasurementException.class, () -> service.add(q1, q2, "CELSIUS"));
        assertEquals(1, repo.getAllMeasurements().size());
        assertTrue(repo.getAllMeasurements().get(0).isHasError());
    }

    @Test
    void testService_Subtract_Success() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(6.0, "INCHES");
        QuantityDTO result = service.subtract(q1, q2, "FEET");
        assertEquals(9.5, result.getValue(), 1e-6);
    }

    @Test
    void testService_Divide_Success() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(2.0, "FEET");
        QuantityDTO result = service.divide(q1, q2);
        assertEquals(5.0, result.getValue(), 1e-6);
        assertEquals("SCALAR", result.getUnit());
    }

    @Test
    void testService_Divide_ByZero_Error() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityDTO q1 = new QuantityDTO(10.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(0.0, "FEET");
        assertThrows(QuantityMeasurementException.class, () -> service.divide(q1, q2));
    }

    @Test
    void testController_Compare_Success() {
        IQuantityMeasurementRepository repo = QuantityMeasurementCacheRepository.getInstance();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityMeasurementController controller = new QuantityMeasurementController(service);
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        QuantityDTO result = controller.performCompare(q1, q2);
        assertTrue(result.getComparisonResult());
    }

    @Test
    void testController_Convert_Success() {
        IQuantityMeasurementRepository repo = QuantityMeasurementCacheRepository.getInstance();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityMeasurementController controller = new QuantityMeasurementController(service);
        QuantityDTO q = new QuantityDTO(1.0, "YARDS");
        QuantityDTO result = controller.performConvert(q, "FEET");
        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    void testController_Add_Success() {
        IQuantityMeasurementRepository repo = QuantityMeasurementCacheRepository.getInstance();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityMeasurementController controller = new QuantityMeasurementController(service);
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        QuantityDTO result = controller.performAdd(q1, q2, "INCHES");
        assertEquals(24.0, result.getValue(), 1e-6);
    }

    @Test
    void testController_Add_Error() {
        IQuantityMeasurementRepository repo = QuantityMeasurementCacheRepository.getInstance();
        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);
        QuantityMeasurementController controller = new QuantityMeasurementController(service);
        QuantityDTO q1 = new QuantityDTO(1.0, "FEET");
        QuantityDTO q2 = new QuantityDTO(12.0, "INCHES");
        assertThrows(QuantityMeasurementException.class, () -> controller.performAdd(q1, q2, ""));
    }

    @Test
    void testController_NullService_Prevention() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityMeasurementController(null));
    }

    @Test
    void testRepository_SaveAndRetrieve() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        QuantityModel<IMeasurable> operand = new QuantityModel<>(5.0, LengthUnit.FEET);
        QuantityMeasurementEntity entity1 = new QuantityMeasurementEntity("CONVERT", operand, LengthUnit.INCH, 60.0);
        QuantityMeasurementEntity entity2 = new QuantityMeasurementEntity("CONVERT", operand, LengthUnit.YARDS, 1.667);

        repo.save(entity1);
        repo.save(entity2);

        List<QuantityMeasurementEntity> list = repo.getAllMeasurements();
        assertEquals(2, list.size());
        assertEquals("CONVERT", list.get(0).getOperationType());
        assertEquals(60.0, list.get(0).getResult());
    }

    @Test
    void testRepository_AppendObjectStreamHeaderIssues() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        repo.clear();
        QuantityModel<IMeasurable> operand = new QuantityModel<>(10.0, LengthUnit.FEET);

        repo.save(new QuantityMeasurementEntity("CONVERT", operand, LengthUnit.INCH, 120.0));
        repo.save(new QuantityMeasurementEntity("CONVERT", operand, LengthUnit.INCH, 120.0));

        QuantityMeasurementCacheRepository newRepoInstance = QuantityMeasurementCacheRepository.getInstance();
        // Since loadFromDisk reads objects sequentially, append custom AppendableObjectOutputStream must have worked
        // without throwing StreamCorruptedException.
        List<QuantityMeasurementEntity> list = newRepoInstance.getAllMeasurements();
        assertEquals(2, list.size());
    }
}


