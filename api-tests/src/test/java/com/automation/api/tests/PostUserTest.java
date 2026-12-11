
package com.automation.api.tests;

import com.automation.api.base.BaseApiTest;
import com.automation.api.factory.ApiSpecFactory;
import com.automation.api.factory.ApiResponseSpecFactory;
import com.automation.core.logger.FrameworkLogger;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PostUserTest extends BaseApiTest {

    @Test(groups = "api")
    public void createUserTest() {

        FrameworkLogger.info("Starting Create User API test");

        String requestBody = """
                {
                    "name": "Dileep",
                    "username": "dileep",
                    "email": "dileep@test.com"
                }
                """;

        given()
                .spec(ApiSpecFactory.getRequestSpec())
                .body(requestBody)

                .when()
                .post("/users")

                .then()
                .spec(ApiResponseSpecFactory.getResponseSpec())
                .statusCode(201)
                .log().all();

        FrameworkLogger.info("Create User API test completed");
    }
}
