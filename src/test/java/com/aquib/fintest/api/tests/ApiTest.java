
package com.aquib.fintest.api.tests;

import com.aquib.fintest.api.specs.RequestSpec;
import com.aquib.fintest.api.specs.ResponseSpec;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import com.aquib.fintest.reporting.ApiTestListener;
import org.testng.annotations.Listeners;

@Listeners(ApiTestListener.class)
public class ApiTest {

    @Test
    public void getCustomer() {

        given()
                .spec(RequestSpec.getRequestSpec())
        .when()
                .get("/services/bank/customers/12212")
        .then()
                .log().all()
                .spec(ResponseSpec.getResponseSpec())
                .body("firstName", equalTo("John"));
    }

    public int getCustomerId() {

        Response response =
                given()
                        .spec(RequestSpec.getRequestSpec())
                        .when()
                        .get("/services/bank/login/john/demo")
                        .then()
                        .spec(ResponseSpec.getResponseSpec())
                        .extract()
                        .response();

        response.then().log().all();
        return response.path("id");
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
                        .extract()
                        .path("[0].id");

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
                .spec(RequestSpec.getRequestSpec())
                .when()
                .get("/services/bank/customers/12434")
                .then()
                .spec(ResponseSpec.getResponseSpec())
                .time(lessThan(5000L));
    }

    @Test
    public void testInvalidLogin() {

        given()
                .spec(RequestSpec.getRequestSpec())
                .when()
                .get("/services/bank/login/invalidUser/invalidPassword")
                .then()
                .statusCode(400);
    }

    @Test(
            enabled = false,
            description = "ParaBank does not enforce authentication on /customers/{id}"
    )
    public void testMissingAuthentication() {

        given()
                .spec(RequestSpec.getRequestSpec())
                .when()
                .get("/services/bank/customers/12434")
                .then()
                .statusCode(401);
    }
}
