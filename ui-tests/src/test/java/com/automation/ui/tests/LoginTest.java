package com.automation.ui.tests;

import com.automation.ui.tests.ui.base.BaseTest;
import com.automation.core.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = "ui")
    public void launchBrowserTest() {

        String url = ConfigReader.getProperty("ui.base.url");
        WebDriver driver = getDriver();
        driver.get(url);
        System.out.println("Page title: " + driver.getTitle());

    }
}