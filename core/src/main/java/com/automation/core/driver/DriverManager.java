package com.automation.core.driver;

import com.automation.core.logger.FrameworkLogger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    private DriverManager() {
    }

    public static void initDriver(String browser) {

        FrameworkLogger.info("Initializing browser: " + browser);

        WebDriver driver = switch (browser.toLowerCase()) {
            case "chrome" -> new ChromeDriver();
            case "firefox" -> new FirefoxDriver();
            default -> throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        };

        DRIVER.set(driver);

        FrameworkLogger.info(browser + " browser initialized successfully");
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {

        if (DRIVER.get() != null) {
            FrameworkLogger.info("Quitting browser");

            DRIVER.get().quit();
            DRIVER.remove();

            FrameworkLogger.info("Browser quit successfully");
        }
    }
}