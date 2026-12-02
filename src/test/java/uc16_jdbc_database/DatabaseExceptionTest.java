package uc16_jdbc_database;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC16: Tests for DatabaseException.
class DatabaseExceptionTest {

    @Test
    void testMessageConstructor() {
        DatabaseException exception = new DatabaseException("Connection failed");

        assertEquals("Connection failed", exception.getMessage());
        assertNull(exception.getCause());
        assertInstanceOf(RuntimeException.class, exception);
    }

    @Test
    void testMessageAndCauseConstructor() {
        Throwable cause = new IllegalStateException("Underlying SQL state");
        DatabaseException exception = new DatabaseException("Query error", cause);

        assertEquals("Query error", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
