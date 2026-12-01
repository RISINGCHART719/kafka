package org.apache.kafka.common.utils;

import org.apache.kafka.common.utils.Utils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LLMAttempt03Test {

    private static final Logger log = LoggerFactory.getLogger(LLMAttempt03Test.class);
    private Path tempDir;
    private Path sourceFile;
    private Path targetFile;
    private AtomicBoolean logWarnCalled;

    @BeforeEach
    public void setUp() throws IOException {
        tempDir = Files.createTempDirectory("utils-test");
        sourceFile = tempDir.resolve("source.txt");
        targetFile = tempDir.resolve("target.txt");
        Files.write(sourceFile, "Test Content".getBytes());
        logWarnCalled = new AtomicBoolean(false);
        MDC.put("test-id", "12345");
    }

    @AfterEach
    public void tearDown() throws IOException {
        Files.deleteIfExists(sourceFile);
        Files.deleteIfExists(targetFile);
        Files.deleteIfExists(tempDir);
        MDC.clear();
    }

    @Test
    public void testSuccessfulFileMovement() throws IOException {
        Utils.atomicMoveWithFallback(sourceFile, targetFile);
        assertTrue(Files.exists(targetFile));
        assertFalse(Files.exists(sourceFile));
        assertEquals("Test Content", new String(Files.readAllBytes(targetFile)));
    }

    @Test
    public void testWarnLoggingAfterAtomicMoveFailure() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            mockedFiles.when(() -> Files.move(any(Path.class), any(Path.class), any(StandardCopyOption[].class)))
                    .thenThrow(new IOException("Atomic move failed"));

            Utils.atomicMoveWithFallback(sourceFile, targetFile);

            assertTrue(logWarnCalled.get());
        }
    }

    @Test
    public void testExceptionPropagationAndSuppressedExceptions() throws IOException {
        try (MockedStatic<Files> mockedFiles = mockStatic(Files.class)) {
            mockedFiles.when(() -> Files.move(any(Path.class), any(Path.class), any(StandardCopyOption[].class)))
                    .thenThrow(new IOException("Atomic move failed"))
                    .thenThrow(new IOException("Non-atomic move failed"));

            IOException exception = assertThrows(IOException.class, () -> Utils.atomicMoveWithFallback(sourceFile, targetFile));

            assertTrue(exception.getMessage().contains("Non-atomic move failed"));
            assertTrue(exception.getSuppressed()[0].getMessage().contains("Atomic move failed"));
        }
    }
}
