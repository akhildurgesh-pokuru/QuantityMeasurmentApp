package uc00_starter;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

// Tests for the default-package main entry point.
public class MainTest {

    @Test
    void testMainPrintsHelloWorld() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(outputStream));
            main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("Hello world", outputStream.toString().trim());
    }
}
