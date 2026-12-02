package uc01_feet_equality;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC1: Tests for FeetMeasurment.
public class FeetMeasurmentTest {

    @Test
    public void testEqualFeet() {
        FeetMeasurment.Feet feet1 = new FeetMeasurment.Feet(1.0);
        FeetMeasurment.Feet feet2 = new FeetMeasurment.Feet(1.0);
        FeetMeasurment.Feet feet3 = new FeetMeasurment.Feet(2.0);

        assertTrue(feet1.equals(feet2));
        assertFalse(feet1.equals(feet3));
    }

    @Test
    public void testEquals_SameReferenceAndNullAndDifferentType() {
        FeetMeasurment.Feet feet = new FeetMeasurment.Feet(1.0);

        assertTrue(feet.equals(feet));
        assertFalse(feet.equals(null));
        assertFalse(feet.equals("1.0"));
    }

    @Test
    public void testMainMethodRunsWithoutError() {
        assertDoesNotThrow(() -> FeetMeasurment.main(new String[0]));
    }
}
