package uc15_n_tier_architecture;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Contract tests for IQuantityMeasurementService.
class IQuantityMeasurementServiceTest {

    @Test
    void testServiceContractAllFiveOperations() {
        List<QuantityMeasurementEntity> saved = new ArrayList<>();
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

        IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(repo);

        QuantityDTO feet = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO inches = new QuantityDTO(12.0, "LENGTH", "INCHES");

        assertEquals(Boolean.TRUE, service.compare(feet, inches).getComparisonResult());
        assertEquals(12.0, service.convert(feet, "INCHES").getResult().getValue(), 1e-6);
        assertEquals(2.0, service.add(feet, inches, "FEET").getResult().getValue(), 1e-6);
        assertEquals(0.0, service.subtract(feet, inches, "FEET").getResult().getValue(), 1e-6);
        assertEquals(1.0, service.divide(feet, inches).getScalarResult(), 1e-6);
        assertEquals(5, saved.size());
    }
}
