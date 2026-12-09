package com.app.quantitymeasurement.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityApiExceptionTest {

    @Test
    void testMessageConstructor() {
        QuantityApiException exception = new QuantityApiException("Invalid API request");

        assertEquals("Invalid API request", exception.getMessage());
        assertNull(exception.getCause());
        assertInstanceOf(RuntimeException.class, exception);
    }

    @Test
    void testMessageAndCauseConstructor() {
        Throwable cause = new IllegalArgumentException("Bad measurement type");
        QuantityApiException exception = new QuantityApiException("ADD Error", cause);

        assertEquals("ADD Error", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
