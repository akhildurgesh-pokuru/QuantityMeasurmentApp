package uc15_n_tier_architecture;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC15 / UC16: Tests for QuantityMeasurementEntity.
class QuantityMeasurementEntityTest {

    @Test
    void testQuantityResultFactoryAndToString() {
        QuantityDTO first = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(12.0, "LENGTH", "INCHES");
        QuantityDTO result = new QuantityDTO(2.0, "LENGTH", "FEET");

        QuantityMeasurementEntity entity =
                QuantityMeasurementEntity.quantityResult("ADD", first, second, result);

        assertEquals("ADD", entity.getOperation());
        assertEquals(first, entity.getFirst());
        assertEquals(second, entity.getSecond());
        assertEquals(result, entity.getResult());
        assertNull(entity.getComparisonResult());
        assertNull(entity.getScalarResult());
        assertFalse(entity.hasError());
        assertNotNull(entity.getTimestamp());
        assertEquals("ADD result: 2.0 FEET", entity.toString());
    }

    @Test
    void testComparisonDivisionErrorAndFromDatabaseFactories() {
        QuantityDTO first = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(12.0, "LENGTH", "INCHES");

        QuantityMeasurementEntity cmp = QuantityMeasurementEntity.comparison(first, second, true);
        assertEquals(Boolean.TRUE, cmp.getComparisonResult());
        assertEquals("COMPARE result: true", cmp.toString());

        QuantityMeasurementEntity div = QuantityMeasurementEntity.division(first, second, 1.0);
        assertEquals(1.0, div.getScalarResult());
        assertEquals("DIVIDE result: 1.0", div.toString());

        QuantityMeasurementEntity err = QuantityMeasurementEntity.error("DIVIDE", first, second, "Division by zero");
        assertTrue(err.hasError());
        assertEquals("Division by zero", err.getErrorMessage());
        assertEquals("DIVIDE ERROR: Division by zero", err.toString());

        QuantityMeasurementEntity fromDb = QuantityMeasurementEntity.fromDatabase(
                "COMPARE", first, second, null, true, null, null, "2026-01-01T10:00:00");
        assertEquals("2026-01-01T10:00:00", fromDb.getTimestamp());
        assertEquals(Boolean.TRUE, fromDb.getComparisonResult());
    }
}
