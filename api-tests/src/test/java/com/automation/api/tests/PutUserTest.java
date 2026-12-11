
package com.automation.api.tests;

import com.automation.api.base.BaseApiTest;
import com.automation.api.factory.ApiSpecFactory;
import com.automation.api.factory.ApiResponseSpecFactory;
import com.automation.core.logger.FrameworkLogger;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PutUserTest extends BaseApiTest {

    @Test(groups = "api")
    public void updateUserTest() {

        FrameworkLogger.info("Starting Update User API test");

        String requestBody = """
                {
                    "id": 1,
                    "name": "Dileep Updated",
                    "username": "dileep",
                    "email": "dileep@test.com"
                }
                """;

        given()
                .spec(ApiSpecFactory.getRequestSpec())
                .body(requestBody)

                .when()
                .put("/users/1")

                .then()
                .spec(ApiResponseSpecFactory.getResponseSpec())
                .statusCode(200)
                .log().all();

        FrameworkLogger.info("Update User API test completed");
    }
}
