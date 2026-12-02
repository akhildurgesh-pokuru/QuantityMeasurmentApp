package uc15_n_tier_architecture;

import org.junit.jupiter.api.Test;
import uc03_to_uc08_length_measurement.LengthUnit;
import uc09_weight_measurement.WeightUnit;
import uc10_generic_quantity.Quantity;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Tests for QuantityModel.
class QuantityModelTest {

    @Test
    void testModelGettersToQuantityAndToString() {
        QuantityModel<LengthUnit> model = new QuantityModel<>(2.5, LengthUnit.FEET);

        assertEquals(2.5, model.getValue());
        assertEquals(LengthUnit.FEET, model.getUnit());
        assertEquals("2.5 FEET", model.toString());

        Quantity<LengthUnit> quantity = model.toQuantity();
        assertEquals(2.5, quantity.getValue());
        assertEquals(LengthUnit.FEET, quantity.getUnit());
    }

    @Test
    void testModelRejectsNonFiniteValueAndNullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityModel<>(Double.NaN, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityModel<>(Double.NEGATIVE_INFINITY, WeightUnit.KILOGRAM));
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityModel<>(1.0, null));
    }
}
