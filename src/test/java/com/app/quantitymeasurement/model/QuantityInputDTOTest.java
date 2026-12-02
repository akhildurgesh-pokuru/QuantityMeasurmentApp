package com.app.quantitymeasurement.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class QuantityInputDTOTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testValidQuantityInputDTO() {
        QuantityDTO first = new QuantityDTO(1.0, "FEET", "LengthUnit");
        QuantityDTO second = new QuantityDTO(12.0, "INCHES", "LengthUnit");
        QuantityInputDTO input = new QuantityInputDTO(first, second, "YARDS");

        Set<ConstraintViolation<QuantityInputDTO>> violations = validator.validate(input);
        assertTrue(violations.isEmpty());
        assertEquals(first, input.thisQuantityDTO());
        assertEquals(second, input.thatQuantityDTO());
        assertEquals("YARDS", input.targetUnit());
    }

    @Test
    void testValidationFailsWhenFirstQuantityMissingOrNestedInvalid() {
        QuantityInputDTO missingFirst = new QuantityInputDTO(null, null, "INCHES");
        assertFalse(validator.validate(missingFirst).isEmpty());

        QuantityDTO invalidSecond = new QuantityDTO(Double.NaN, "INCHES", "LengthUnit");
        QuantityInputDTO nestedInvalid = new QuantityInputDTO(
                new QuantityDTO(1.0, "FEET", "LengthUnit"),
                invalidSecond,
                null);
        assertFalse(validator.validate(nestedInvalid).isEmpty());
    }
}
