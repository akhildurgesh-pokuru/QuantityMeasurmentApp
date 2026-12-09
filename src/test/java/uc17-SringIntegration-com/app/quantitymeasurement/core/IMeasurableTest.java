package com.app.quantitymeasurement.core;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class IMeasurableTest {

    private static final class StubUnit implements IMeasurable {
        private final boolean supported;

        StubUnit(boolean supported) {
            this.supported = supported;
        }

        @Override
        public BigDecimal getConversionFactor() {
            return BigDecimal.ONE;
        }

        @Override
        public double convertToBaseUnit(double value) {
            return value;
        }

        @Override
        public double convertFromBaseUnit(double baseValue) {
            return baseValue;
        }

        @Override
        public String getUnitName() {
            return "STUB";
        }

        @Override
        public BigDecimal normalizedBaseValue(double value) {
            return BigDecimal.valueOf(value);
        }

        @Override
        public boolean supportsArithmetic() {
            return supported;
        }
    }

    @Test
    void testSupportsArithmeticDefaultMethods() {
        IMeasurable supportedUnit = new StubUnit(true);

        assertTrue(supportedUnit.supportsArithmetic());
        assertTrue(supportedUnit.supportsAddition());
        assertTrue(supportedUnit.supportsSubtraction());
        assertTrue(supportedUnit.supportsDivision());

        assertDoesNotThrow(() -> supportedUnit.validateOperationSupport("ADD"));
        assertDoesNotThrow(() -> supportedUnit.validateOperationSupport("SUBTRACT"));
        assertDoesNotThrow(() -> supportedUnit.validateOperationSupport("DIVIDE"));
    }

    @Test
    void testValidateOperationSupportErrors() {
        IMeasurable unsupportedUnit = new StubUnit(false);

        assertThrows(UnsupportedOperationException.class,
                () -> unsupportedUnit.validateOperationSupport("ADDITION"));
        assertThrows(UnsupportedOperationException.class,
                () -> unsupportedUnit.validateOperationSupport("SUBTRACTION"));
        assertThrows(UnsupportedOperationException.class,
                () -> unsupportedUnit.validateOperationSupport("DIVISION"));
        assertThrows(IllegalArgumentException.class,
                () -> unsupportedUnit.validateOperationSupport(null));
        assertThrows(IllegalArgumentException.class,
                () -> unsupportedUnit.validateOperationSupport("POWER"));
    }
}
