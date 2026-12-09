package com.app.quantitymeasurement.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LengthUnitTest {

    private static final double EPSILON = 1e-6;

    @Test
    void testConversionsAndUnitNames() {
        assertEquals("FEET", LengthUnit.FEET.getUnitName());
        assertEquals("INCHES", LengthUnit.INCHES.getUnitName());
        assertEquals("YARDS", LengthUnit.YARDS.getUnitName());
        assertEquals("CENTIMETERS", LengthUnit.CENTIMETERS.getUnitName());

        assertEquals(1.0, LengthUnit.INCHES.convertToBaseUnit(12.0), EPSILON);
        assertEquals(3.0, LengthUnit.YARDS.convertToBaseUnit(1.0), EPSILON);
        assertEquals(1.0, LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), EPSILON);
        assertEquals(12.0, LengthUnit.INCHES.convertFromBaseUnit(1.0), EPSILON);
        assertEquals(30.48, LengthUnit.CENTIMETERS.convertFromBaseUnit(1.0), EPSILON);
    }

    @Test
    void testNormalizationAndValidation() {
        assertEquals(0,
                LengthUnit.FEET.normalizedBaseValue(1.0)
                        .compareTo(LengthUnit.INCHES.normalizedBaseValue(12.0)));
        assertEquals(0,
                LengthUnit.YARDS.normalizedBaseValue(1.0)
                        .compareTo(LengthUnit.FEET.normalizedBaseValue(3.0)));

        assertThrows(IllegalArgumentException.class,
                () -> LengthUnit.FEET.convertToBaseUnit(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> LengthUnit.INCHES.convertFromBaseUnit(Double.POSITIVE_INFINITY));
    }
}
