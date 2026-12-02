package uc15_n_tier_architecture;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Tests for QuantityMeasurementServiceImpl.
class QuantityMeasurementServiceImplTest {

    private List<QuantityMeasurementEntity> saved;
    private QuantityMeasurementServiceImpl service;

    @BeforeEach
    void setUp() {
        saved = new ArrayList<>();
        IQuantityMeasurementRepository repo = new IQuantityMeasurementRepository() {
            @Override
            public void save(QuantityMeasurementEntity entity) {
                saved.add(entity);
            }

            @Override
            public List<QuantityMeasurementEntity> getAllMeasurements() {
                return new ArrayList<>(saved);
            }
        };
        service = new QuantityMeasurementServiceImpl(repo);
    }

    @Test
    void testConstructorRejectsNullRepository() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityMeasurementServiceImpl(null));
    }

    @Test
    void testCompareConvertAddSubtractDivideAcrossCategories() {
        QuantityDTO oneKg = new QuantityDTO(1.0, "WEIGHT", "KILOGRAM");
        QuantityDTO fiveHundredGrams = new QuantityDTO(500.0, "WEIGHT", "GRAM");

        assertEquals(Boolean.FALSE, service.compare(oneKg, fiveHundredGrams).getComparisonResult());
        assertEquals(1000.0, service.convert(oneKg, "GRAM").getResult().getValue(), 1e-5);
        assertEquals(1.5, service.add(oneKg, fiveHundredGrams, null).getResult().getValue(), 1e-5);
        assertEquals(500.0, service.subtract(oneKg, fiveHundredGrams, "GRAM").getResult().getValue(), 1e-5);
        assertEquals(2.0, service.divide(oneKg, fiveHundredGrams).getScalarResult(), 1e-5);
        assertEquals(5, saved.size());
    }

    @Test
    void testErrorsAreRecordedAsEntities() {
        QuantityDTO length = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO weight = new QuantityDTO(1.0, "WEIGHT", "KILOGRAM");
        QuantityDTO temp = new QuantityDTO(25.0, "TEMPERATURE", "CELSIUS");
        QuantityDTO invalidUnit = new QuantityDTO(1.0, "LENGTH", "INVALID_UNIT");

        QuantityMeasurementEntity mixed = service.add(length, weight, "FEET");
        assertTrue(mixed.hasError());

        QuantityMeasurementEntity tempAdd = service.add(temp, temp, "CELSIUS");
        assertTrue(tempAdd.hasError());

        QuantityMeasurementEntity badUnit = service.convert(invalidUnit, "FEET");
        assertTrue(badUnit.hasError());

        assertEquals(3, saved.size());
    }
}
