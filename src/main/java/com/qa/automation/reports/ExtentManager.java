package com.qa.automation.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.qa.automation.config.ConfigReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ExtentManager {

    private static final DateTimeFormatter REPORT_TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private static volatile ExtentReports extentReports;

    private ExtentManager() {
    }

    public static ExtentReports getInstance() {
        if (extentReports == null) {
            synchronized (ExtentManager.class) {
                if (extentReports == null) {
                    extentReports = buildReports();
                }
            }
        }
        return extentReports;
    }

    public static synchronized void flush() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    private static ExtentReports buildReports() {
        ConfigReader config = ConfigReader.getInstance();
        Path reportDirectory = Paths.get(config.getReportOutputDirectory());
        createDirectoryIfMissing(reportDirectory);

        String fileName = String.format("extent-report_%s.html", LocalDateTime.now().format(REPORT_TIMESTAMP));
        Path reportFile = reportDirectory.resolve(fileName);

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportFile.toFile());
        sparkReporter.config().setDocumentTitle(config.getReportDocumentTitle());
        sparkReporter.config().setReportName(config.getReportName());
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setEncoding("UTF-8");

        ExtentReports reports = new ExtentReports();
        reports.attachReporter(sparkReporter);
        reports.setSystemInfo("Application", "qa-practice.netlify.app/bugs-form");
        reports.setSystemInfo("Browser", config.getBrowser());
        reports.setSystemInfo("Headless", String.valueOf(config.isHeadless()));
        reports.setSystemInfo("Java Version", System.getProperty("java.version"));
        reports.setSystemInfo("Operating System", System.getProperty("os.name"));
        return reports;
    }

    private static void createDirectoryIfMissing(Path directory) {
        try {
            Files.createDirectories(directory);
        } catch (IOException ex) {
            throw new IllegalStateException("Unable to create report directory: " + directory, ex);
        }
    }
}
