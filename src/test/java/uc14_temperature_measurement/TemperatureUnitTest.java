package uc14_temperature_measurement;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

// UC14: Tests for TemperatureUnit enum.
class TemperatureUnitTest {

    private static final double EPSILON = 1e-6;

    @Test
    void testConversionsAndNormalization() {
        assertEquals("CELSIUS", TemperatureUnit.CELSIUS.getUnitName());
        assertEquals("FAHRENHEIT", TemperatureUnit.FAHRENHEIT.getUnitName());
        assertEquals("KELVIN", TemperatureUnit.KELVIN.getUnitName());
        assertEquals(BigDecimal.ONE, TemperatureUnit.CELSIUS.getConversionFactor());

        assertEquals(0.0, TemperatureUnit.FAHRENHEIT.convertToBaseUnit(32.0), EPSILON);
        assertEquals(212.0, TemperatureUnit.FAHRENHEIT.convertFromBaseUnit(100.0), EPSILON);
        assertEquals(0.0, TemperatureUnit.KELVIN.convertToBaseUnit(273.15), EPSILON);
        assertEquals(273.15, TemperatureUnit.KELVIN.convertFromBaseUnit(0.0), EPSILON);

        assertEquals(0,
                TemperatureUnit.CELSIUS.normalizedBaseValue(0.0)
                        .compareTo(TemperatureUnit.FAHRENHEIT.normalizedBaseValue(32.0)));
    }

    @Test
    void testUnsupportedArithmeticAndValidation() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
        assertThrows(UnsupportedOperationException.class,
                () -> TemperatureUnit.CELSIUS.validateOperationSupport("ADD"));
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUnit.KELVIN.convertToBaseUnit(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUnit.FAHRENHEIT.convertFromBaseUnit(Double.POSITIVE_INFINITY));
    }
}
