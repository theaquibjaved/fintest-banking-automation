package com.aquib.fintest.api.tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ApiTest {

    @Test
    public void getCustomer(){
        given()
                .baseUri("http://localhost:8080/parabank")

        .when()
                .get("/services/bank/customers/"+ getCustomerId())

        .then()
                .statusCode(200)
                .body("customer.firstName", equalTo("Aquib"));
    }

    public int getCustomerId() {

        String customerId =
            given()
                    .baseUri("http://localhost:8080/parabank")
            .when()
                    .get("/services/bank/login/aquib/password")
            .then()
                    .statusCode(200)
                    .extract().path("customer.id")
                    .toString();

        return Integer.parseInt(customerId);
    }
}
