
package com.automation.api.tests;

import com.automation.api.base.BaseApiTest;
import com.automation.api.factory.ApiSpecFactory;
import com.automation.api.factory.ApiResponseSpecFactory;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetUserTest extends BaseApiTest {

    @Test(groups = "api")
    public void getUserTest() {

        given()
                .spec(ApiSpecFactory.getRequestSpec())

                .when()
                .get("/users/1")

                .then()
                .spec(ApiResponseSpecFactory.getResponseSpec())
                .statusCode(200)
                .log().all();
    }
}
