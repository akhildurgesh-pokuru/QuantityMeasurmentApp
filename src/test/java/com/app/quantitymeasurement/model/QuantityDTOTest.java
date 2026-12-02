package com.app.quantitymeasurement.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class QuantityDTOTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testValidQuantityDTO() {
        QuantityDTO dto = new QuantityDTO(1.0, "FEET", "LengthUnit");
        Set<ConstraintViolation<QuantityDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty());
        assertTrue(dto.isFiniteValue());
        assertEquals(1.0, dto.value());
        assertEquals("FEET", dto.unit());
        assertEquals("LengthUnit", dto.measurementType());
    }

    @Test
    void testValidationFailsForInvalidFields() {
        QuantityDTO nullValue = new QuantityDTO(null, "FEET", "LengthUnit");
        assertFalse(validator.validate(nullValue).isEmpty());
        assertTrue(nullValue.isFiniteValue());

        QuantityDTO blankUnit = new QuantityDTO(1.0, "  ", "LengthUnit");
        assertFalse(validator.validate(blankUnit).isEmpty());

        QuantityDTO blankType = new QuantityDTO(1.0, "FEET", "");
        assertFalse(validator.validate(blankType).isEmpty());

        QuantityDTO nanValue = new QuantityDTO(Double.NaN, "FEET", "LengthUnit");
        assertFalse(nanValue.isFiniteValue());
        assertFalse(validator.validate(nanValue).isEmpty());

        QuantityDTO infValue = new QuantityDTO(Double.POSITIVE_INFINITY, "FEET", "LengthUnit");
        assertFalse(infValue.isFiniteValue());
        assertFalse(validator.validate(infValue).isEmpty());
    }
}
