package com.automation.ui.tests.ui.base;

import com.automation.core.config.ConfigReader;
import com.automation.core.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        System.out.println("BeforeMethod started");

        String browser = ConfigReader.getProperty("browser");

        System.out.println("Browser: " + browser);

        DriverManager.initDriver(browser);

        System.out.println("Driver: " + DriverManager.getDriver());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}