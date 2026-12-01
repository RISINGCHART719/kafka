package org.apache.kafka.common.utils;

import org.apache.log4j.Logger;
import org.apache.log4j.Level;
import org.apache.log4j.AppenderSkeleton;
import org.apache.log4j.spi.LoggingEvent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.io.File;
import java.io.IOException;
import java.io.FileChannel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class LLMAttempt04Test {

    private static final Logger log = Logger.getLogger(Utils.class);

    @Test
    public void testAtomicMoveWithFallbackLogsWarning() throws IOException {
        Path tempDir = Files.createTempDirectory("test");
        Path source = tempDir.resolve("source.txt");
        Path target = tempDir.resolve("target.txt");

        // Create a mock appender to capture logging events
        AppenderSkeleton mockAppender = new AppenderSkeleton() {
            @Override
            public void doAppend(LoggingEvent event) {
                // Capture the event
            }

            @Override
            public void close() {}

            @Override
            public boolean requiresLayout() {
                return false;
            }
        };

        // Add the mock appender to the logger
        log.addAppender(mockAppender);

        try {
            // Simulate a failure in atomic move
            Files.createFile(source);
            Files.createFile(target);
            Files.setReadOnly(source);
            Files.setReadOnly(target);

            // Call the method under test
            Assertions.assertThrows(IOException.class, () -> Utils.atomicMoveWithFallback(source, target));

            // Verify that a WARN level logging event was emitted
            Assertions.assertTrue(mockAppender.getEvents().stream()
                    .anyMatch(event -> event.getLevel() == Level.WARN && event.getMessage().toString().contains("Failed atomic move of")));
        } finally {
            // Remove the mock appender and restore logging configuration
            log.removeAppender(mockAppender);
        }

        // Clean up test-owned files and directories
        Files.deleteIfExists(source);
        Files.deleteIfExists(target);
        Files.deleteIfExists(tempDir);
    }
}
