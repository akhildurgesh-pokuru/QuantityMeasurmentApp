package com.app.quantitymeasurement.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SupportsArithmeticTest {

    @Test
    void testSupportsArithmeticLambda() {
        SupportsArithmetic alwaysTrue = () -> true;
        SupportsArithmetic alwaysFalse = () -> false;

        assertTrue(alwaysTrue.isSupported());
        assertFalse(alwaysFalse.isSupported());
    }
}
