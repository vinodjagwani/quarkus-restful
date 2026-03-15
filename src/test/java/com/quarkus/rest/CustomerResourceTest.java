package com.quarkus.rest;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class CustomerResourceTest {
    @Test
    void testGetCustomerEndpoint() {
        given()
          .when().get("/customer/count")
          .then()
             .statusCode(200)
             .body(is("0"));
    }

}