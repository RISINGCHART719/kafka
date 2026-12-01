package org.apache.kafka.common.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;
import org.apache.log4j.Logger;
import org.apache.log4j.Level;
import org.apache.log4j.AppenderSkeleton;
import org.apache.log4j.spi.LoggingEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class LLMAttempt07Test {

    private static final Logger log = Logger.getLogger(Utils.class);

    @Test
    public void testAtomicMoveWithFallbackLogsWarning() throws IOException {
        Path tempDir = Files.createTempDirectory("test");
        Path source = tempDir.resolve("source.txt");
        Path target = tempDir.resolve("target.txt");

        // Create a mock appender to capture logging events
        List<LoggingEvent> events = new ArrayList<>();
        AppenderSkeleton mockAppender = new AppenderSkeleton() {
            @Override
            protected void append(LoggingEvent event) {
                events.add(event);
            }

            @Override
            public void close() {}

            @Override
            public boolean requiresLayout() {
                return false;
            }
        };

        // Save and restore the original logger level
        Level originalLevel = log.getLevel();
        log.setLevel(Level.WARN);
        log.addAppender(mockAppender);

        try {
            // Simulate a failure in atomic move
            // Files.createFile(source);
            // Files.createFile(target);

            // Call the method under test
            Assertions.assertThrows(IOException.class, () -> Utils.atomicMoveWithFallback(source, target));

            // Verify that a WARN level logging event was emitted
            Assertions.assertTrue(events.stream()
                    .anyMatch(event -> event.getLevel() == Level.WARN && event.getMessage().toString().contains("Failed atomic move of")));
        } finally {
            // Remove the mock appender and restore logging configuration
            log.removeAppender(mockAppender);
            log.setLevel(originalLevel);

            // Clean up test-owned files and directories
            Files.deleteIfExists(source);
            Files.deleteIfExists(target);
            Files.deleteIfExists(tempDir);
        }
    }
}
