package uc03_to_uc08_length_measurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC3 / UC8: Tests for LengthUnit enum.
class LengthUnitTest {

    private static final double EPSILON = 1e-6;

    @Test
    void testUnitNamesAndConversionFactors() {
        assertEquals("FEET", LengthUnit.FEET.getUnitName());
        assertEquals("INCHES", LengthUnit.INCHES.getUnitName());
        assertEquals("YARDS", LengthUnit.YARDS.getUnitName());
        assertEquals("CENTIMETERS", LengthUnit.CENTIMETERS.getUnitName());

        assertEquals(12, LengthUnit.FEET.getConversionFactor().intValue());
        assertEquals(1, LengthUnit.INCHES.getConversionFactor().intValue());
        assertEquals(36, LengthUnit.YARDS.getConversionFactor().intValue());
    }

    @Test
    void testBaseUnitConversionsAndNormalization() {
        assertEquals(1.0, LengthUnit.FEET.convertToBaseUnit(1.0), EPSILON);
        assertEquals(1.0, LengthUnit.INCHES.convertToBaseUnit(12.0), EPSILON);
        assertEquals(3.0, LengthUnit.YARDS.convertToBaseUnit(1.0), EPSILON);
        assertEquals(12.0, LengthUnit.INCHES.convertFromBaseUnit(1.0), EPSILON);
        assertEquals(30.48, LengthUnit.CENTIMETERS.convertFromBaseUnit(1.0), EPSILON);

        assertEquals(0,
                LengthUnit.FEET.normalizedBaseValue(1.0)
                        .compareTo(LengthUnit.INCHES.normalizedBaseValue(12.0)));
    }

    @Test
    void testNonFiniteValueThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> LengthUnit.FEET.convertToBaseUnit(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> LengthUnit.INCHES.convertFromBaseUnit(Double.POSITIVE_INFINITY));
        assertThrows(IllegalArgumentException.class,
                () -> LengthUnit.YARDS.normalizedInches(Double.NEGATIVE_INFINITY));
    }
}
