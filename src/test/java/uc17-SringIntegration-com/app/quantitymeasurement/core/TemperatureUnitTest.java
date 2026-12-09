package com.app.quantitymeasurement.core;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureUnitTest {

    private static final double EPSILON = 1e-6;

    @Test
    void testConversionsAndNormalization() {
        assertEquals("CELSIUS", TemperatureUnit.CELSIUS.getUnitName());
        assertEquals("FAHRENHEIT", TemperatureUnit.FAHRENHEIT.getUnitName());
        assertEquals("KELVIN", TemperatureUnit.KELVIN.getUnitName());
        assertEquals(BigDecimal.ONE, TemperatureUnit.CELSIUS.getConversionFactor());

        assertEquals(100.0, TemperatureUnit.CELSIUS.convertToBaseUnit(100.0), EPSILON);
        assertEquals(0.0, TemperatureUnit.FAHRENHEIT.convertToBaseUnit(32.0), EPSILON);
        assertEquals(212.0, TemperatureUnit.FAHRENHEIT.convertFromBaseUnit(100.0), EPSILON);
        assertEquals(0.0, TemperatureUnit.KELVIN.convertToBaseUnit(273.15), EPSILON);
        assertEquals(273.15, TemperatureUnit.KELVIN.convertFromBaseUnit(0.0), EPSILON);

        assertEquals(0,
                TemperatureUnit.CELSIUS.normalizedBaseValue(0.0)
                        .compareTo(TemperatureUnit.KELVIN.normalizedBaseValue(273.15)));
    }

    @Test
    void testArithmeticUnsupportedAndValidation() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
        assertThrows(UnsupportedOperationException.class,
                () -> TemperatureUnit.FAHRENHEIT.validateOperationSupport("ADD"));
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUnit.CELSIUS.convertToBaseUnit(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUnit.KELVIN.convertFromBaseUnit(Double.POSITIVE_INFINITY));
    }
}
