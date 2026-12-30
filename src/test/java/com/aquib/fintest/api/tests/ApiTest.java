package com.aquib.fintest.api.tests;

import com.aquib.fintest.api.specs.RequestSpec;
import com.aquib.fintest.api.specs.ResponseSpec;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

public class ApiTest {

    @Test
    public void getCustomer(){
        given()
                .baseUri("https://parabank.parasoft.com/parabank")

        .when()
                .get("/services/bank/customers/12212")

        .then()
                .statusCode(200)
                .body("customer.firstName", equalTo("John"));
    }

    public int getCustomerId() {

        String customerId =
            given()
                    .baseUri("https://parabank.parasoft.com/parabank")
            .when()
                    .get("/services/bank/login/john/demo")
            .then()
                    .statusCode(200)
                    .extract().path("customer.id")
                    .toString();

        return Integer.parseInt(customerId);
    }



    @Test
    public void createAccount() {
        int customerId = getCustomerId();

        int fromAccountId =
                given()
                        .spec(RequestSpec.getRequestSpec())
                        .when()
                        .get("/services/bank/customers/{id}/accounts", customerId)
                        .then()
                        .spec(ResponseSpec.getResponseSpec())
                        .extract().path("[0].id");

        given()
                .spec(RequestSpec.getRequestSpec())
                .queryParam("customerId", customerId)
                .queryParam("newAccountType", 0)
                .queryParam("fromAccountId", fromAccountId)
        .when()
                .post("/services/bank/createAccount")
        .then()
                .spec(ResponseSpec.getResponseSpec())
                .body("customerId", equalTo(customerId))
                .body("type", equalTo("CHECKING"));
    }

    @Test
    public void validateCustomerResponseTime() {
        given()
                .baseUri("https://parabank.parasoft.com/parabank")
        .when()
                .get("/services/bank/customers/12434")
        .then()
                .statusCode(200)
                .time(lessThan(5000L))
                .log().all();
    }

    @Test
    public void testInvalidLogin() {
        given()
                .baseUri("https://parabank.parasoft.com/parabank")
        .when()
                .get("/services/bank/login/invalidUser/invalidPassword")
        .then()
                .log().all()
                .statusCode(400);
    }

    @Test(enabled = false, description = "ParaBank does not enforce auth on /customers/{id}")
    public void testMissingAuthentication() {
        given()
                .baseUri("https://parabank.parasoft.com/parabank")
                .when()
                .get("/services/bank/customers/12434")
                .then()
                .statusCode(401);
    }
}
