package com.app.quantitymeasurement.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementDTOTest {

    @Test
    void testFromEntityWithResultAndInputs() {
        QuantityDTO first = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityDTO second = new QuantityDTO(12.0, "INCHES", "LengthUnit");
        QuantityDTO result = new QuantityDTO(2.0, "FEET", "LengthUnit");

        QuantityMeasurementEntity entity = new QuantityMeasurementEntity("ADD", first, second);
        entity.setQuantityResult(result);
        entity.onCreate();

        QuantityMeasurementDTO dto = QuantityMeasurementDTO.fromEntity(entity);

        assertEquals("ADD", dto.operation());
        assertEquals(first, dto.thisQuantityDTO());
        assertEquals(second, dto.thatQuantityDTO());
        assertEquals(result, dto.resultQuantityDTO());
        assertNull(dto.comparisonResult());
        assertNull(dto.scalarResult());
        assertFalse(dto.error());
        assertNull(dto.errorMessage());
        assertNotNull(dto.createdAt());
    }

    @Test
    void testFromEntityWithComparisonScalarAndError() {
        QuantityDTO first = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityMeasurementEntity cmpEntity = new QuantityMeasurementEntity("COMPARE", first, null);
        cmpEntity.setComparisonResult(true);
        cmpEntity.setScalarResult(1.0);
        cmpEntity.setErrorMessage("Sample error");

        QuantityMeasurementDTO dto = QuantityMeasurementDTO.fromEntity(cmpEntity);

        assertEquals(first, dto.thisQuantityDTO());
        assertNull(dto.thatQuantityDTO());
        assertNull(dto.resultQuantityDTO());
        assertEquals(Boolean.TRUE, dto.comparisonResult());
        assertEquals(1.0, dto.scalarResult());
        assertTrue(dto.error());
        assertEquals("Sample error", dto.errorMessage());
    }
}
