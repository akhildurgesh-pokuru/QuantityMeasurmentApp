package uc16_jdbc_database;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC16: Tests for ApplicationConfig.
class ApplicationConfigTest {

    @AfterEach
    void clearSystemProperties() {
        System.clearProperty("repository.type");
        System.clearProperty("db.url");
        System.clearProperty("db.username");
        System.clearProperty("db.password");
        System.clearProperty("db.pool.maximumSize");
        System.clearProperty("custom.int.key");
    }

    @Test
    void testDefaultValuesWhenPropertiesMissing() {
        ApplicationConfig config = new ApplicationConfig();

        assertEquals("database", config.getRepositoryType());
        assertEquals("jdbc:h2:file:./data/quantity_measurement", config.getDatabaseUrl());
        assertEquals("sa", config.getDatabaseUsername());
        assertEquals("", config.getDatabasePassword());
        assertEquals(5, config.getInt("db.pool.maximumSize", 5));
    }

    @Test
    void testLoadsPropertiesFromApplicationProperties() {
        ApplicationConfig config = new ApplicationConfig();

        assertEquals("quantity-measurement-app", config.get("spring.application.name", ""));
        assertEquals(8080, config.getInt("server.port", 0));
    }

    @Test
    void testSystemPropertyOverridesDefaultAndFileSettings() {
        System.setProperty("repository.type", "cache");
        System.setProperty("db.url", "jdbc:h2:mem:override_db");
        System.setProperty("db.username", "admin");
        System.setProperty("db.password", "secret");
        System.setProperty("custom.int.key", "42");

        ApplicationConfig config = new ApplicationConfig();

        assertEquals("cache", config.getRepositoryType());
        assertEquals("jdbc:h2:mem:override_db", config.getDatabaseUrl());
        assertEquals("admin", config.getDatabaseUsername());
        assertEquals("secret", config.getDatabasePassword());
        assertEquals(42, config.getInt("custom.int.key", 10));
    }

    @Test
    void testGetIntThrowsForNonNumericValue() {
        System.setProperty("custom.int.key", "not-a-number");
        ApplicationConfig config = new ApplicationConfig();

        assertThrows(NumberFormatException.class, () -> config.getInt("custom.int.key", 10));
    }
}
