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



    @Test
    public void createAccount() {

        int customerId = getCustomerId();

        given()
                .spec(RequestSpec.getRequestSpec())
                .formParam("customerId", customerId)
                .formParam("newAccountType", 0)
                .formParam("fromAccountId", 13566)
        .when()
                .post("/services_proxy/bank/createAccount")
        .then()
                .spec(ResponseSpec.getResponseSpec())
                .body("customerId", equalTo(customerId))
                .body("type", equalTo("CHECKING"))
                .body("balance", equalTo(0));
    }

    @Test
    public void validateCustomerResponseTime() {
        given()
                .baseUri("http://localhost:8080/parabank")
        .when()
                .get("/services/bank/customers/12434")
        .then()
                .statusCode(200)
                .time(lessThan(5000L))
                .log().all();
    }

    @Test
    public void testInvalidAuthentication() {

        given()
                .baseUri("http://localhost:8080/parabank")
                .auth().basic("invalidUser", "invalidPassword")
        .when()
                .get("/services/bank/customers/12434")
        .then()
                .statusCode(401)
                .log().all();
    }

    @Test
    public void testMissingAuthentication() {

        given()
                .baseUri("http://localhost:8080/parabank")
        .when()
                .get("/services/bank/customers/12434")
        .then()
                .statusCode(401)
                .log().all();
    }
}
