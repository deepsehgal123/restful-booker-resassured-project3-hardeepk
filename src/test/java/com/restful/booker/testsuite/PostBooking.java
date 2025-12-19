package com.restful.booker.testsuite;

import com.restful.booker.model.BookingDates;
import com.restful.booker.model.BookingPojo;
import com.restful.booker.testbase.TestBase;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Test;


public class PostBooking extends TestBase {

        @Test
        public void createBooking() {
            BookingDates bookingDates = new BookingDates();
            bookingDates.setCheckin("2025-12-18");
            bookingDates.setCheckout("2025-12-20");
            BookingPojo bookingPojo = new BookingPojo();
            bookingPojo.setFirstname("Dhruval");
            bookingPojo.setLastname("Soni");
            bookingPojo.setTotalprice(200);
            bookingPojo.setDepositpaid(true);
            bookingPojo.setBookingdates(bookingDates);
            bookingPojo.setAdditionalneeds("No needs");


            Response response = SerenityRest.given()
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + "b19bf8c46402f6c" )
                    .when()
                    .body(bookingPojo)
                    .post();
            response.then().log().all().statusCode(200);
        }
    }


