package com.automation.api.factory;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public final class ApiSpecFactory {

    private ApiSpecFactory() {
    }

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setContentType("application/json")
                .build();
    }
}
