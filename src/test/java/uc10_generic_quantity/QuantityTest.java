package uc10_generic_quantity;

import org.junit.jupiter.api.Test;
import uc03_to_uc08_length_measurement.LengthUnit;
import uc09_weight_measurement.WeightUnit;
import uc14_temperature_measurement.TemperatureUnit;

import static org.junit.jupiter.api.Assertions.*;

// UC10 - UC14: Tests for generic Quantity<U>.
class QuantityTest {

    private static final double EPSILON = 1e-6;

    @Test
    void testEqualityHashCodeAndToString() {
        Quantity<LengthUnit> feet = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> inches = new Quantity<>(12.0, LengthUnit.INCHES);
        Quantity<WeightUnit> kg = new Quantity<>(1.0, WeightUnit.KILOGRAM);

        assertEquals(feet, inches);
        assertEquals(feet.hashCode(), inches.hashCode());
        assertNotEquals(feet, kg);
        assertNotEquals(feet, null);
        assertNotEquals(feet, "1.0 FEET");
        assertEquals("1.0 FEET", feet.toString());
    }

    @Test
    void testConversionAndArithmetic() {
        Quantity<LengthUnit> twoFeet = new Quantity<>(2.0, LengthUnit.FEET);
        Quantity<LengthUnit> twelveInches = new Quantity<>(12.0, LengthUnit.INCHES);

        assertEquals(24.0, twoFeet.convertTo(LengthUnit.INCHES).getValue(), EPSILON);
        assertEquals(3.0, twoFeet.add(twelveInches).getValue(), EPSILON);
        assertEquals(36.0, Quantity.add(twoFeet, twelveInches, LengthUnit.INCHES).getValue(), EPSILON);
        assertEquals(1.0, twoFeet.subtract(twelveInches).getValue(), EPSILON);
        assertEquals(2.0, twoFeet.divide(twelveInches), EPSILON);
    }

    @Test
    void testValidationAndErrorCases() {
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.NaN, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(1.0, null));

        Quantity<LengthUnit> zero = new Quantity<>(0.0, LengthUnit.FEET);
        Quantity<LengthUnit> one = new Quantity<>(1.0, LengthUnit.FEET);
        assertThrows(ArithmeticException.class, () -> one.divide(zero));

        Quantity<TemperatureUnit> c1 = new Quantity<>(10.0, TemperatureUnit.CELSIUS);
        Quantity<TemperatureUnit> c2 = new Quantity<>(20.0, TemperatureUnit.CELSIUS);
        assertThrows(UnsupportedOperationException.class, () -> c1.add(c2));
    }
}
