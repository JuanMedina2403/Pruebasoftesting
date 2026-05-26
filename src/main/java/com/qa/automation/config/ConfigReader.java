package com.qa.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final String BROWSER_SYSTEM_PROPERTY = "browser";
    private static final String HEADLESS_SYSTEM_PROPERTY = "headless";

    private static volatile ConfigReader instance;

    private final Properties properties;

    private ConfigReader() {
        this.properties = loadProperties();
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    public String getApplicationUrl() {
        return getRequiredProperty("app.url");
    }

    public String getBrowser() {
        String systemBrowser = System.getProperty(BROWSER_SYSTEM_PROPERTY);
        if (systemBrowser != null && !systemBrowser.isBlank()) {
            return systemBrowser.toLowerCase();
        }
        return getRequiredProperty("browser").toLowerCase();
    }

    public boolean isHeadless() {
        String systemHeadless = System.getProperty(HEADLESS_SYSTEM_PROPERTY);
        if (systemHeadless != null && !systemHeadless.isBlank()) {
            return Boolean.parseBoolean(systemHeadless);
        }
        return Boolean.parseBoolean(getRequiredProperty("headless"));
    }

    public Duration getImplicitTimeout() {
        return Duration.ofSeconds(Long.parseLong(getRequiredProperty("timeout.implicit")));
    }

    public Duration getExplicitTimeout() {
        return Duration.ofSeconds(Long.parseLong(getRequiredProperty("timeout.explicit")));
    }

    public Duration getPageLoadTimeout() {
        return Duration.ofSeconds(Long.parseLong(getRequiredProperty("timeout.pageload")));
    }

    public String getApplicantDataPath() {
        return getRequiredProperty("testdata.applicant.path");
    }

    public String getReportOutputDirectory() {
        return getRequiredProperty("report.output.directory");
    }

    public String getScreenshotOutputDirectory() {
        return getRequiredProperty("screenshot.output.directory");
    }

    public String getReportDocumentTitle() {
        return getRequiredProperty("report.document.title");
    }

    public String getReportName() {
        return getRequiredProperty("report.name");
    }

    private Properties loadProperties() {
        Properties loaded = new Properties();
        try (InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (stream == null) {
                throw new IllegalStateException("Configuration file not found in classpath: " + CONFIG_FILE);
            }
            loaded.load(stream);
        } catch (IOException ex) {
            throw new IllegalStateException("Unable to load configuration file: " + CONFIG_FILE, ex);
        }
        return loaded;
    }

    private String getRequiredProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required property: " + key);
        }
        return value.trim();
    }
}
