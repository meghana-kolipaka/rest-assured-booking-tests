package com.meghana.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;

import java.util.Map;

import static io.restassured.RestAssured.given;

/** Common setup and helper methods shared by all test classes. */
public class BaseTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
        // Print request and response details only when a check fails
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    protected Map<String, Object> bookingBody(String firstName, int price) {
        return Map.of(
                "firstname", firstName,
                "lastname", "Tester",
                "totalprice", price,
                "depositpaid", true,
                "bookingdates", Map.of("checkin", "2027-01-10", "checkout", "2027-01-15"),
                "additionalneeds", "Breakfast");
    }

    protected int createBooking() {
        return given()
                .contentType(ContentType.JSON)
                .accept("application/json")
                .body(bookingBody("Asha", 1500))
                .when().post("/booking")
                .then().statusCode(200)
                .extract().path("bookingid");
    }

    protected String getToken() {
        // Public demo credentials published by the Restful Booker practice API
        return given()
                .contentType(ContentType.JSON)
                .body(Map.of("username", "admin", "password", "password123"))
                .when().post("/auth")
                .then().statusCode(200)
                .extract().path("token");
    }
}
