package com.meghana.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

/** Negative tests: the API should reject invalid or unauthorised requests. */
public class BookingNegativeTest extends BaseTest {

    @Test
    public void unknownBookingReturns404() {
        given().accept("application/json")
                .when().get("/booking/999999999")
                .then().statusCode(404);
    }

    @Test
    public void wrongPasswordGivesNoToken() {
        // This API answers 200 with an error message instead of 401
        given().contentType(ContentType.JSON)
                .body(Map.of("username", "admin", "password", "wrong"))
                .when().post("/auth")
                .then().statusCode(200)
                .body("reason", equalTo("Bad credentials"));
    }

    @Test
    public void updateWithoutTokenIsForbidden() {
        int id = createBooking();

        given().contentType(ContentType.JSON).accept("application/json")
                .body(bookingBody("Intruder", 1))
                .when().put("/booking/" + id)
                .then().statusCode(403);
    }

    @Test
    public void deleteWithoutTokenIsForbidden() {
        int id = createBooking();

        given().when().delete("/booking/" + id).then().statusCode(403);
    }

    @Test
    public void createWithMissingFieldsFails() {
        // Known weakness of this API: it returns 500, though 400 would be correct
        given().contentType(ContentType.JSON).accept("application/json")
                .body(Map.of("firstname", "OnlyName"))
                .when().post("/booking")
                .then().statusCode(500);
    }
}
