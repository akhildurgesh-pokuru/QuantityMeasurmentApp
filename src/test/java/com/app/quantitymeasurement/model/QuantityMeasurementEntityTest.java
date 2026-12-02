package com.app.quantitymeasurement.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementEntityTest {

    @Test
    void testEntityConstructionAndSetters() {
        QuantityDTO first = new QuantityDTO(2.0, "KILOGRAM", "WeightUnit");
        QuantityDTO second = new QuantityDTO(500.0, "GRAM", "WeightUnit");
        QuantityDTO result = new QuantityDTO(2.5, "KILOGRAM", "WeightUnit");

        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("ADD", first, second);
        entity.setQuantityResult(result);
        entity.setComparisonResult(false);
        entity.setScalarResult(4.0);
        entity.onCreate();

        assertNull(entity.getId());
        assertEquals("ADD", entity.getOperation());
        assertEquals(2.0, entity.getFirstValue());
        assertEquals("KILOGRAM", entity.getFirstUnit());
        assertEquals("WeightUnit", entity.getFirstType());
        assertEquals(500.0, entity.getSecondValue());
        assertEquals("GRAM", entity.getSecondUnit());
        assertEquals("WeightUnit", entity.getSecondType());
        assertEquals(2.5, entity.getResultValue());
        assertEquals("KILOGRAM", entity.getResultUnit());
        assertEquals("WeightUnit", entity.getResultType());
        assertEquals(Boolean.FALSE, entity.getComparisonResult());
        assertEquals(4.0, entity.getScalarResult());
        assertFalse(entity.isError());
        assertNull(entity.getErrorMessage());
        assertNotNull(entity.getCreatedAt());
    }

    @Test
    void testSetErrorMessageAndNullQuantities() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("CONVERT", null, null);
        entity.setErrorMessage("Unsupported unit");
        entity.onCreate();

        assertNull(entity.getFirstValue());
        assertNull(entity.getSecondValue());
        assertTrue(entity.isError());
        assertEquals("Unsupported unit", entity.getErrorMessage());
    }
}
