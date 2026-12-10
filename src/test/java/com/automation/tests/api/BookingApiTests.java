package com.automation.tests.api;

import com.automation.api.ApiSpecifications;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class BookingApiTests {

    @Test(description = "Verify booking list endpoint returns success")
    public void getBookingIds() {
        given()
                .spec(ApiSpecifications.bookingRequestSpec())
        .when()
                .get("/booking")
        .then()
                .statusCode(200)
                .body("$", notNullValue());
    }

    @Test(description = "Create, retrieve, update and delete a booking")
    public void bookingCrudFlow() {
        Map<String, Object> booking = new HashMap<>();
        booking.put("firstname", "Murthy");
        booking.put("lastname", "Automation");
        booking.put("totalprice", 450);
        booking.put("depositpaid", true);
        booking.put("additionalneeds", "Breakfast");

        Map<String, String> dates = new HashMap<>();
        dates.put("checkin", "2026-12-15");
        dates.put("checkout", "2026-12-20");
        booking.put("bookingdates", dates);

        Response createResponse = given()
                .spec(ApiSpecifications.bookingRequestSpec())
                .body(booking)
        .when()
                .post("/booking");

        Assert.assertEquals(createResponse.statusCode(), 200, "Booking creation should return HTTP 200.");
        int bookingId = createResponse.jsonPath().getInt("bookingid");
        Assert.assertTrue(bookingId > 0, "Booking ID should be generated.");

        given()
                .spec(ApiSpecifications.bookingRequestSpec())
        .when()
                .get("/booking/{id}", bookingId)
        .then()
                .statusCode(200)
                .body("firstname", org.hamcrest.Matchers.equalTo("Murthy"));

        Map<String, Object> updatedBooking = new HashMap<>(booking);
        updatedBooking.put("firstname", "MurthyUpdated");

        String token = given()
                .spec(ApiSpecifications.bookingRequestSpec())
                .body(Map.of("username", "admin", "password", "password123"))
        .when()
                .post("/auth")
        .then()
                .statusCode(200)
                .extract()
                .path("token");

        given()
                .spec(ApiSpecifications.bookingRequestSpec())
                .cookie("token", token)
                .body(updatedBooking)
        .when()
                .put("/booking/{id}", bookingId)
        .then()
                .statusCode(200)
                .body("firstname", org.hamcrest.Matchers.equalTo("MurthyUpdated"));

        given()
                .spec(ApiSpecifications.bookingRequestSpec())
                .cookie("token", token)
        .when()
                .delete("/booking/{id}", bookingId)
        .then()
                .statusCode(201);

        given()
                .spec(ApiSpecifications.bookingRequestSpec())
        .when()
                .get("/booking/{id}", bookingId)
        .then()
                .statusCode(404);
    }
}
