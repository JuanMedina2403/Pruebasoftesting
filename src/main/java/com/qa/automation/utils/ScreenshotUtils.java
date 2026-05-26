package com.qa.automation.utils;

import com.qa.automation.config.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtils() {
    }

    public static String captureScreenshot(WebDriver driver, String testName) {
        if (driver == null) {
            LOGGER.warn("WebDriver is null; cannot capture screenshot for test {}", testName);
            return null;
        }
        try {
            Path source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Path destination = buildDestinationPath(testName);
            Files.createDirectories(destination.getParent());
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            LOGGER.info("Screenshot saved at: {}", destination.toAbsolutePath());
            return destination.toAbsolutePath().toString();
        } catch (IOException ex) {
            LOGGER.error("Failed to save screenshot for test {}", testName, ex);
            return null;
        }
    }

    private static Path buildDestinationPath(String testName) {
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);
        String safeName = sanitize(testName);
        String fileName = String.format("%s_%s.png", safeName, timestamp);
        return Paths.get(ConfigReader.getInstance().getScreenshotOutputDirectory(), fileName);
    }

    private static String sanitize(String value) {
        if (value == null || value.isBlank()) {
            return "screenshot";
        }
        return value.replaceAll("[^a-zA-Z0-9_-]", "_");
    }
}
