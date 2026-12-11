package com.automation.ui.tests.ui.base;

import com.automation.core.config.ConfigReader;
import com.automation.core.driver.DriverManager;
import com.automation.core.logger.FrameworkLogger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        FrameworkLogger.info("BeforeMethod started");

        String browser = ConfigReader.getProperty("browser");

        FrameworkLogger.info("Browser: " + browser);

        DriverManager.initDriver(browser);

        FrameworkLogger.info("Driver initialized: " + DriverManager.getDriver());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        FrameworkLogger.info("Closing browser");
        DriverManager.quitDriver();
        FrameworkLogger.info("Browser closed");
    }

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}