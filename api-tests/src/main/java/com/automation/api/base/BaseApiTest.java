package com.automation.api.base;

import com.automation.core.config.ConfigReader;
import com.automation.core.logger.FrameworkLogger;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class BaseApiTest {

    @BeforeMethod(alwaysRun = true)
    public void setUpApi() {

        RestAssured.baseURI =
                ConfigReader.getProperty("api.base.url");

        FrameworkLogger.info("API Base URI: " + RestAssured.baseURI);
    }
}