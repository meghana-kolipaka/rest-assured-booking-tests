package com.meghana.tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/** Positive tests: create, read, update and delete a booking. */
public class BookingCrudTest extends BaseTest {

    @Test
    public void healthCheckReturns201() {
        given().when().get("/ping").then().statusCode(201);
    }

    @Test
    public void getAllBookingsReturnsList() {
        given().accept("application/json")
                .when().get("/booking")
                .then().statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    public void createBookingReturnsSavedData() {
        given().contentType(ContentType.JSON).accept("application/json")
                .body(bookingBody("Ravi", 2000))
                .when().post("/booking")
                .then().statusCode(200)
                .body("bookingid", notNullValue())
                .body("booking.firstname", equalTo("Ravi"))
                .body("booking.totalprice", equalTo(2000))
                .body("booking.bookingdates.checkin", equalTo("2027-01-10"));
    }

    @Test
    public void getBookingByIdReturnsCorrectBooking() {
        int id = createBooking();

        given().accept("application/json").pathParam("id", id)
                .when().get("/booking/{id}")
                .then().statusCode(200)
                .body("firstname", equalTo("Asha"))
                .body("totalprice", equalTo(1500));
    }

    @Test
    public void updateBookingWithPut() {
        int id = createBooking();

        given().contentType(ContentType.JSON).accept("application/json")
                .cookie("token", getToken())
                .body(bookingBody("Kiran", 2500))
                .when().put("/booking/" + id)
                .then().statusCode(200)
                .body("firstname", equalTo("Kiran"))
                .body("totalprice", equalTo(2500));
    }

    @Test
    public void partialUpdateWithPatch() {
        int id = createBooking();

        given().contentType(ContentType.JSON).accept("application/json")
                .cookie("token", getToken())
                .body(Map.of("firstname", "Neha"))
                .when().patch("/booking/" + id)
                .then().statusCode(200)
                .body("firstname", equalTo("Neha"))
                .body("lastname", equalTo("Tester"));
    }

    @Test
    public void deleteBookingRemovesIt() {
        int id = createBooking();

        given().cookie("token", getToken())
                .when().delete("/booking/" + id)
                .then().statusCode(201); // this API returns 201 for delete

        given().accept("application/json")
                .when().get("/booking/" + id)
                .then().statusCode(404);
    }
}
