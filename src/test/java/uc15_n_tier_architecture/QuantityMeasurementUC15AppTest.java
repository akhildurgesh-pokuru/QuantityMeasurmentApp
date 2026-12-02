package uc15_n_tier_architecture;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

// UC15: Tests for QuantityMeasurementUC15App.
class QuantityMeasurementUC15AppTest {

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
    void testMainExecutesFullNTierWorkflow() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            QuantityMeasurementUC15App.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String text = output.toString();
        assertTrue(text.contains("UC15: N-TIER ARCHITECTURE"));
        assertTrue(text.contains("COMPARE result: true"));
        assertTrue(text.contains("UC15 COMPLETED"));
    }
}
