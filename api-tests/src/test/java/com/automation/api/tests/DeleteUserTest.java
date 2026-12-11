package com.automation.api.tests;

import com.automation.api.base.BaseApiTest;
import com.automation.api.factory.ApiSpecFactory;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTest extends BaseApiTest {

    @Test(groups = "api")
    public void deleteUserTest() {

        given()
                .spec(ApiSpecFactory.getRequestSpec())

                .when()
                .delete("/users/1")

                .then()
                .statusCode(200)
                .log().all();
    }
}