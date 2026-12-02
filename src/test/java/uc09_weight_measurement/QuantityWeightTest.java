package uc09_weight_measurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// UC9: Tests for QuantityWeight.
class QuantityWeightTest {

    private static final double EPSILON = 1e-5;

    @Test
    void testEqualityAndConversion() {
        QuantityWeight oneKg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight thousandGrams = new QuantityWeight(1000.0, WeightUnit.GRAM);

        assertEquals(oneKg, thousandGrams);
        assertEquals(oneKg.hashCode(), thousandGrams.hashCode());
        assertEquals(1000.0, oneKg.convertTo(WeightUnit.GRAM).getValue(), EPSILON);
        assertEquals(1.0, QuantityWeight.convert(1000.0, WeightUnit.GRAM, WeightUnit.KILOGRAM), EPSILON);
    }

    @Test
    void testAdditionWithImplicitAndExplicitTargetUnit() {
        QuantityWeight oneKg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight fiveHundredGrams = new QuantityWeight(500.0, WeightUnit.GRAM);

        QuantityWeight implicit = oneKg.add(fiveHundredGrams);
        assertEquals(1.5, implicit.getValue(), EPSILON);
        assertEquals(WeightUnit.KILOGRAM, implicit.getUnit());

        QuantityWeight explicit = oneKg.add(fiveHundredGrams, WeightUnit.GRAM);
        assertEquals(1500.0, explicit.getValue(), EPSILON);
        assertEquals(WeightUnit.GRAM, explicit.getUnit());
    }

    @Test
    void testInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(Double.NaN, WeightUnit.KILOGRAM));
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(1.0, null));
    }
}
