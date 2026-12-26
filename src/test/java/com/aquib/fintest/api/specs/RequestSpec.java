
package com.aquib.fintest.api.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri("http://localhost:8080/parabank")
                .setAuth(io.restassured.RestAssured.basic("aquib", "password"))
                .setContentType("application/x-www-form-urlencoded")
                .build();
    }
}
