package uc14_temperature_measurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC14: Tests for SupportsArithmetic functional interface.
class SupportsArithmeticTest {

    @Test
    void testFunctionalInterfaceWithLambda() {
        SupportsArithmetic supported = () -> true;
        SupportsArithmetic unsupported = () -> false;

        assertTrue(supported.isSupported());
        assertFalse(unsupported.isSupported());
    }
}
