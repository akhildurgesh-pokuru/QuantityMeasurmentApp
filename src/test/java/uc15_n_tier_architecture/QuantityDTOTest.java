package uc15_n_tier_architecture;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Tests for QuantityDTO.
class QuantityDTOTest {

    @Test
    void testConstructorNormalizesCaseAndWhitespace() {
        QuantityDTO dto = new QuantityDTO(12.5, "  length ", " inches ");

        assertEquals(12.5, dto.getValue());
        assertEquals("LENGTH", dto.getMeasurementType());
        assertEquals("INCHES", dto.getUnit());
        assertEquals("12.5 INCHES", dto.toString());
    }

    @Test
    void testConstructorRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityDTO(Double.NaN, "LENGTH", "FEET"));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityDTO(Double.POSITIVE_INFINITY, "LENGTH", "FEET"));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityDTO(1.0, null, "FEET"));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityDTO(1.0, "   ", "FEET"));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityDTO(1.0, "LENGTH", null));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityDTO(1.0, "LENGTH", "   "));
    }
}
