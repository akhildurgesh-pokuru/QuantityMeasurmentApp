package uc16_jdbc_database;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

// UC16: Tests for QuantityMeasurementUC16App.
class QuantityMeasurementUC16AppTest {

    @AfterEach
    void clearProperties() {
        System.clearProperty("repository.type");
        System.clearProperty("db.url");
        System.clearProperty("db.username");
        System.clearProperty("db.password");
    }

    @Test
    void testMainRunsWithInMemoryDatabaseRepository() {
        String dbName = "uc16_app_" + UUID.randomUUID().toString().replace("-", "");
        System.setProperty("repository.type", "database");
        System.setProperty("db.url", "jdbc:h2:mem:" + dbName + ";DB_CLOSE_DELAY=-1");
        System.setProperty("db.username", "sa");
        System.setProperty("db.password", "");

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            QuantityMeasurementUC16App.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String text = output.toString();
        assertTrue(text.contains("COMPARE result: true"));
        assertTrue(text.contains("ADD result: 2.0 FEET"));
        assertTrue(text.contains("SUBTRACT result: 5.0 KILOGRAM"));
    }

    @Test
    void testMainRejectsUnknownRepositoryType() {
        System.setProperty("repository.type", "unknown_repo");

        assertThrows(IllegalArgumentException.class,
                () -> QuantityMeasurementUC16App.main(new String[0]));
    }
}
