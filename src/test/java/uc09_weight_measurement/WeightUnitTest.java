package uc09_weight_measurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC9 / UC10: Tests for WeightUnit enum.
class WeightUnitTest {

    private static final double EPSILON = 1e-5;

    @Test
    void testUnitNamesAndBaseUnitConversions() {
        assertEquals("KILOGRAM", WeightUnit.KILOGRAM.getUnitName());
        assertEquals("GRAM", WeightUnit.GRAM.getUnitName());
        assertEquals("POUND", WeightUnit.POUND.getUnitName());

        assertEquals(1.0, WeightUnit.GRAM.convertToBaseUnit(1000.0), EPSILON);
        assertEquals(1000.0, WeightUnit.GRAM.convertFromBaseUnit(1.0), EPSILON);
        assertEquals(0.453592, WeightUnit.POUND.convertToBaseUnit(1.0), EPSILON);
        assertEquals(2.20462, WeightUnit.POUND.convertFromBaseUnit(1.0), 1e-4);
    }

    @Test
    void testNormalizedBaseValueAndInvalidValues() {
        assertEquals(0,
                WeightUnit.KILOGRAM.normalizedBaseValue(1.0)
                        .compareTo(WeightUnit.GRAM.normalizedBaseValue(1000.0)));

        assertThrows(IllegalArgumentException.class,
                () -> WeightUnit.KILOGRAM.convertToBaseUnit(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> WeightUnit.GRAM.convertFromBaseUnit(Double.POSITIVE_INFINITY));
    }
}
