package uc15_n_tier_architecture;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Tests for QuantityMeasurementCacheRepository.
class QuantityMeasurementCacheRepositoryTest {

    private static final Path HISTORY_FILE = Path.of("quantity-measurement-history.ser");
    private byte[] originalBytes;
    private boolean fileExisted;

    @BeforeEach
    void backupHistoryFile() throws IOException {
        fileExisted = Files.exists(HISTORY_FILE);
        if (fileExisted) {
            originalBytes = Files.readAllBytes(HISTORY_FILE);
        }
    }

    @AfterEach
    void restoreHistoryFile() throws IOException {
        if (fileExisted) {
            Files.write(HISTORY_FILE, originalBytes);
        } else {
            Files.deleteIfExists(HISTORY_FILE);
        }
    }

    @Test
    void testGetInstanceIsSingleton() {
        QuantityMeasurementCacheRepository first = QuantityMeasurementCacheRepository.getInstance();
        QuantityMeasurementCacheRepository second = QuantityMeasurementCacheRepository.getInstance();

        assertSame(first, second);
    }

    @Test
    void testSaveRejectsNullEntity() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();

        assertThrows(IllegalArgumentException.class, () -> repo.save(null));
    }

    @Test
    void testSaveAndGetAllMeasurementsReturnsDefensiveCopy() {
        QuantityMeasurementCacheRepository repo = QuantityMeasurementCacheRepository.getInstance();
        int initialSize = repo.getAllMeasurements().size();

        QuantityDTO first = new QuantityDTO(1.0, "LENGTH", "FEET");
        QuantityDTO second = new QuantityDTO(12.0, "LENGTH", "INCHES");
        QuantityMeasurementEntity entity = QuantityMeasurementEntity.comparison(first, second, true);

        repo.save(entity);

        List<QuantityMeasurementEntity> all = repo.getAllMeasurements();
        assertEquals(initialSize + 1, all.size());
        assertTrue(Files.exists(HISTORY_FILE));

        all.clear();
        assertEquals(initialSize + 1, repo.getAllMeasurements().size());
    }
}
