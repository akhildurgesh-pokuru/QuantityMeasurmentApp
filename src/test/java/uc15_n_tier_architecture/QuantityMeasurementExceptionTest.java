package uc15_n_tier_architecture;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Tests for QuantityMeasurementException.
class QuantityMeasurementExceptionTest {

    @Test
    void testMessageConstructor() {
        QuantityMeasurementException exception =
                new QuantityMeasurementException("Invalid operation");

        assertEquals("Invalid operation", exception.getMessage());
        assertNull(exception.getCause());
        assertInstanceOf(RuntimeException.class, exception);
    }

    @Test
    void testMessageAndCauseConstructor() {
        Throwable cause = new IllegalArgumentException("Bad unit");
        QuantityMeasurementException exception =
                new QuantityMeasurementException("Conversion failed", cause);

        assertEquals("Conversion failed", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
