package org.apache.kafka.common.utils;

import org.apache.kafka.common.utils.Utils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.mockito.Mockito;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LLMAttempt01Test {

    private Path source;
    private Path target;
    private Path parentDir;
    private Logger logger;

    @BeforeEach
    public void setUp() throws IOException {
        source = Files.createTempFile("source", ".tmp");
        target = Files.createTempFile("target", ".tmp");
        parentDir = target.getParent();
        logger = Logger.getLogger(Utils.class.getName());
    }

    @AfterEach
    public void tearDown() throws IOException {
        Files.deleteIfExists(source);
        Files.deleteIfExists(target);
        Files.deleteIfExists(parentDir);
    }

    @Test
    @Timeout(5)
    public void testSuccessfulAtomicFileMove() throws IOException {
        // Mock the logger to capture log messages
        Logger mockLogger = mock(Logger.class);
        doNothing().when(mockLogger).log(any(Level.class), anyString(), any(Throwable.class));
        Utils.setLogger(mockLogger);

        // Perform the atomic move
        Utils.atomicMoveWithFallback(source, target);

        // Verify that the atomic move was successful
        assertTrue(Files.exists(target));
        assertFalse(Files.exists(source));

        // Verify that no WARN or DEBUG logs were produced
        verify(mockLogger, never()).log(Level.WARNING, anyString(), any(Throwable.class));
        verify(mockLogger, never()).log(Level.FINE, anyString());

        // Reset the logger
        Utils.setLogger(logger);
    }

    @Test
    @Timeout(5)
    public void testWarnLogAfterAtomicMoveFailure() throws IOException {
        // Mock the logger to capture log messages
        Logger mockLogger = mock(Logger.class);
        doNothing().when(mockLogger).log(any(Level.class), anyString(), any(Throwable.class));
        Utils.setLogger(mockLogger);

        // Mock the Files.move method to simulate an atomic move failure
        doThrow(new IOException("Atomic move failed")).when(mockLogger).log(any(Level.class), anyString(), any(Throwable.class));

        // Perform the atomic move
        assertThrows(IOException.class, () -> Utils.atomicMoveWithFallback(source, target));

        // Verify that a WARN log was produced
        verify(mockLogger, atLeastOnce()).log(Level.WARNING, "Failed atomic move of {} to {} retrying with a non-atomic move", source, target);

        // Reset the logger
        Utils.setLogger(logger);
    }

    @Test
    @Timeout(5)
    public void testNonAtomicFallbackAndDebugLog() throws IOException {
        // Mock the logger to capture log messages
        Logger mockLogger = mock(Logger.class);
        doNothing().when(mockLogger).log(any(Level.class), anyString(), any(Throwable.class));
        Utils.setLogger(mockLogger);

        // Mock the Files.move method to simulate an atomic move failure
        doThrow(new IOException("Atomic move failed")).when(mockLogger).log(any(Level.class), anyString(), any(Throwable.class));

        // Perform the atomic move
        assertThrows(IOException.class, () -> Utils.atomicMoveWithFallback(source, target));

        // Verify that a DEBUG log was produced
        verify(mockLogger, atLeastOnce()).log(Level.FINE, "Non-atomic move of {} to {} succeeded after atomic move failed", source, target);

        // Reset the logger
        Utils.setLogger(logger);
    }
}
