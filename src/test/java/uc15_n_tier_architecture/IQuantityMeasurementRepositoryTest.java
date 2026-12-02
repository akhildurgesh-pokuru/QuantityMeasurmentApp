package uc15_n_tier_architecture;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// UC15 / UC16: Tests for IQuantityMeasurementRepository default methods.
class IQuantityMeasurementRepositoryTest {

    private static final class InMemoryStubRepository implements IQuantityMeasurementRepository {
        private final List<QuantityMeasurementEntity> list = new ArrayList<>();

        @Override
        public void save(QuantityMeasurementEntity entity) {
            list.add(entity);
        }

        @Override
        public List<QuantityMeasurementEntity> getAllMeasurements() {
            return new ArrayList<>(list);
        }
    }

    @Test
    void testDefaultMethods() {
        IQuantityMeasurementRepository repo = new InMemoryStubRepository();
        assertEquals(0L, repo.getTotalCount());

        QuantityDTO first = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(12.0, "LENGTH", "INCHES");
        repo.save(QuantityMeasurementEntity.comparison(first, second, true));

        assertEquals(1L, repo.getTotalCount());
        assertEquals("Connection pooling not used", repo.getPoolStatistics());
        assertDoesNotThrow(repo::releaseResources);

        assertThrows(UnsupportedOperationException.class,
                () -> repo.getMeasurementsByOperation("COMPARE"));
        assertThrows(UnsupportedOperationException.class,
                () -> repo.getMeasurementsByType("LENGTH"));
        assertThrows(UnsupportedOperationException.class, repo::deleteAll);
    }
}
