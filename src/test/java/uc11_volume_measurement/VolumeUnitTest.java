package uc11_volume_measurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC11: Tests for VolumeUnit enum.
class VolumeUnitTest {

    private static final double EPSILON = 1e-5;

    @Test
    void testUnitNamesAndBaseUnitConversions() {
        assertEquals("LITRE", VolumeUnit.LITRE.getUnitName());
        assertEquals("MILLILITRE", VolumeUnit.MILLILITRE.getUnitName());
        assertEquals("GALLON", VolumeUnit.GALLON.getUnitName());

        assertEquals(1.0, VolumeUnit.MILLILITRE.convertToBaseUnit(1000.0), EPSILON);
        assertEquals(1000.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(1.0), EPSILON);
        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1.0), EPSILON);
        assertEquals(1.0, VolumeUnit.GALLON.convertFromBaseUnit(3.78541), EPSILON);
    }

    @Test
    void testNormalizedBaseValueAndInvalidValues() {
        assertEquals(0,
                VolumeUnit.LITRE.normalizedBaseValue(1.0)
                        .compareTo(VolumeUnit.MILLILITRE.normalizedBaseValue(1000.0)));

        assertThrows(IllegalArgumentException.class,
                () -> VolumeUnit.LITRE.convertToBaseUnit(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> VolumeUnit.MILLILITRE.convertFromBaseUnit(Double.NEGATIVE_INFINITY));
    }
}
