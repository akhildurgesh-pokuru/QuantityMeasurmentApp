package com.app.quantitymeasurement.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityTest {

    private static final double EPSILON = 1e-6;

    @Test
    void testEqualityHashCodeAndToString() {
        Quantity<LengthUnit> oneFoot = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> twelveInches = new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<WeightUnit> oneKg = new Quantity<>(1.0, WeightUnit.KILOGRAM);

        assertEquals(oneFoot, twelveInches);
        assertEquals(oneFoot.hashCode(), twelveInches.hashCode());
        assertNotEquals(oneFoot, oneKg);
        assertNotEquals(oneFoot, null);
        assertEquals("1.0 FEET", oneFoot.toString());
    }

    @Test
    void testConversionAndArithmeticAcrossUnits() {
        Quantity<LengthUnit> twoFeet = new Quantity<>(2.0, LengthUnit.FEET);
        Quantity<LengthUnit> twelveInches = new Quantity<>(12.0, LengthUnit.INCHES);

        assertEquals(24.0, twoFeet.convertTo(LengthUnit.INCHES).getValue(), EPSILON);
        assertEquals(3.0, twoFeet.add(twelveInches).getValue(), EPSILON);
        assertEquals(36.0, Quantity.add(twoFeet, twelveInches, LengthUnit.INCHES).getValue(), EPSILON);
        assertEquals(1.0, twoFeet.subtract(twelveInches).getValue(), EPSILON);
        assertEquals(12.0, twoFeet.subtract(twelveInches, LengthUnit.INCHES).getValue(), EPSILON);
        assertEquals(2.0, twoFeet.divide(twelveInches), EPSILON);
    }

    @Test
    void testValidationAndUnsupportedOperations() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.NaN, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(1.0, null));
        assertThrows(IllegalArgumentException.class, () -> Quantity.add(null, new Quantity<>(1.0, LengthUnit.FEET), LengthUnit.FEET));

        Quantity<LengthUnit> one = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> zero = new Quantity<>(0.0, LengthUnit.INCHES);
        assertThrows(ArithmeticException.class, () -> one.divide(zero));
        assertThrows(IllegalArgumentException.class, () -> one.add(null));
        assertThrows(IllegalArgumentException.class, () -> one.add(one, null));

        Quantity<TemperatureUnit> t1 = new Quantity<>(0.0, TemperatureUnit.CELSIUS);
        Quantity<TemperatureUnit> t2 = new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT);
        assertEquals(t1, t2);
        assertEquals(32.0, t1.convertTo(TemperatureUnit.FAHRENHEIT).getValue(), EPSILON);
        assertThrows(UnsupportedOperationException.class, () -> t1.add(t2));
        assertThrows(UnsupportedOperationException.class, () -> t1.subtract(t2));
        assertThrows(UnsupportedOperationException.class, () -> t1.divide(t2));
    }
}
