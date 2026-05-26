package com.qa.automation.base;

import com.qa.automation.config.ConfigReader;
import com.qa.automation.driver.DriverFactory;
import com.qa.automation.driver.DriverManager;
import com.qa.automation.reports.ExtentManager;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void initializeDriver() {
        ConfigReader config = ConfigReader.getInstance();
        WebDriver driver = DriverFactory.createDriver(config.getBrowser(), config.isHeadless());
        DriverManager.setDriver(driver);
        LOGGER.info("Navigating to: {}", config.getApplicationUrl());
        driver.get(config.getApplicationUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver() {
        DriverManager.quitDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void flushReports() {
        ExtentManager.flush();
    }
}
