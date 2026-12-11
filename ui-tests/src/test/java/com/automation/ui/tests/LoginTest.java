package com.automation.ui.tests;

import com.automation.ui.tests.ui.base.BaseTest;
import com.automation.core.config.ConfigReader;
import com.automation.core.logger.FrameworkLogger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = "ui")
    public void launchBrowserTest() {

        FrameworkLogger.info("Starting browser launch test");

        String url = ConfigReader.getProperty("ui.base.url");

        WebDriver driver = getDriver();
        driver.get(url);

        FrameworkLogger.info("Page title: " + driver.getTitle());
        FrameworkLogger.info("Browser launch test completed");
    }
}