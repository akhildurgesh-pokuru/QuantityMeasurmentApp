package uc15_n_tier_architecture;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Tests for QuantityMeasurementController.
class QuantityMeasurementControllerTest {

    private QuantityMeasurementController controller;

    @BeforeEach
    void setUp() {
        IQuantityMeasurementRepository repo = new IQuantityMeasurementRepository() {
            private final List<QuantityMeasurementEntity> records = new ArrayList<>();

            @Override
            public void save(QuantityMeasurementEntity entity) {
                records.add(entity);
            }

            @Override
            public List<QuantityMeasurementEntity> getAllMeasurements() {
                return new ArrayList<>(records);
            }
        };
        controller = new QuantityMeasurementController(new QuantityMeasurementServiceImpl(repo));
    }

    @Test
    void testConstructorRejectsNullService() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityMeasurementController(null));
    }

    @Test
    void testControllerDelegatesAllOperations() {
        QuantityDTO feet = new QuantityDTO(2.0, "LENGTH", "FEET");
        QuantityDTO inches = new QuantityDTO(12.0, "LENGTH", "INCHES");

        assertEquals(Boolean.FALSE, controller.performComparison(feet, inches).getComparisonResult());
        assertEquals(24.0, controller.performConversion(feet, "INCHES").getResult().getValue(), 1e-6);
        assertEquals(3.0, controller.performAddition(feet, inches, "FEET").getResult().getValue(), 1e-6);
        assertEquals(1.0, controller.performSubtraction(feet, inches, "FEET").getResult().getValue(), 1e-6);
        assertEquals(2.0, controller.performDivision(feet, inches).getScalarResult(), 1e-6);
    }

    @Test
    void testDisplayResultHandlesEntityAndNull() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(out));
            controller.displayResult(null);
            controller.displayResult(QuantityMeasurementEntity.comparison(
                    new QuantityDTO(1.0, "LENGTH", "FEET"),
                    new QuantityDTO(12.0, "LENGTH", "INCHES"),
                    true));
        } finally {
            System.setOut(originalOut);
        }

        String printed = out.toString();
        assertTrue(printed.contains("No result available"));
        assertTrue(printed.contains("COMPARE result: true"));
    }
}
