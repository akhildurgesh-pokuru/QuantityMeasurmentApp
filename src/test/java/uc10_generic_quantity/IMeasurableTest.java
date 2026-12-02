package uc10_generic_quantity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

// UC10 / UC14: Tests for IMeasurable default and contract behavior.
class IMeasurableTest {

    private static final class CustomUnit implements IMeasurable {
        private final boolean arithmeticSupported;

        CustomUnit(boolean arithmeticSupported) {
            this.arithmeticSupported = arithmeticSupported;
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
            return "CUSTOM";
        }

        @Override
        public BigDecimal normalizedBaseValue(double value) {
            return BigDecimal.valueOf(value);
        }

        @Override
        public boolean supportsArithmetic() {
            return arithmeticSupported;
        }
    }

    @Test
    void testDefaultArithmeticSupportIsTrue() {
        IMeasurable unit = new CustomUnit(true);

        assertTrue(unit.supportsArithmetic());
        assertTrue(unit.supportsAddition());
        assertTrue(unit.supportsSubtraction());
        assertTrue(unit.supportsDivision());

        assertDoesNotThrow(() -> unit.validateOperationSupport("ADD"));
        assertDoesNotThrow(() -> unit.validateOperationSupport("ADDITION"));
        assertDoesNotThrow(() -> unit.validateOperationSupport("SUBTRACT"));
        assertDoesNotThrow(() -> unit.validateOperationSupport("SUBTRACTION"));
        assertDoesNotThrow(() -> unit.validateOperationSupport("DIVIDE"));
        assertDoesNotThrow(() -> unit.validateOperationSupport("DIVISION"));
    }

    @Test
    void testValidateOperationSupportThrowsWhenUnsupportedOrInvalid() {
        IMeasurable unsupported = new CustomUnit(false);

        assertThrows(UnsupportedOperationException.class,
                () -> unsupported.validateOperationSupport("ADD"));
        assertThrows(UnsupportedOperationException.class,
                () -> unsupported.validateOperationSupport("SUBTRACT"));
        assertThrows(UnsupportedOperationException.class,
                () -> unsupported.validateOperationSupport("DIVIDE"));
        assertThrows(IllegalArgumentException.class,
                () -> unsupported.validateOperationSupport(null));
        assertThrows(IllegalArgumentException.class,
                () -> unsupported.validateOperationSupport("MULTIPLY"));
    }
}
