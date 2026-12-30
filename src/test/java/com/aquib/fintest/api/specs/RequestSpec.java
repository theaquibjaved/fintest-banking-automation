
package com.aquib.fintest.api.specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri("https://parabank.parasoft.com/parabank")
                .setAccept("application/json")
                .build();
    }
}
