package stepDefinitions;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import constants.BookingEndPoints;
import entities.Booking;
import entities.BookingDates;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import utils.Request;

import java.util.List;
import static org.hamcrest.Matchers.hasKey;

public class BookingSteps
{
    Response response;

    @When("I perform a GET call to the bookings endpoint")
    public void getBookings() throws InterruptedException {
        Thread.sleep(5000);
        response = Request.get(BookingEndPoints.GET_BOOKINGS);
    }

    @And("I verify that the status code is {int}")
    public void verifyStatusCode(int statusCode){
        response.then().assertThat().statusCode(statusCode);
    }

    @And("I verify that the following fields are present inside {string}")
    public void verifyFieldsInsideKey(String key, DataTable fields) {
        List<String> data = fields.transpose().asList(String.class);

        for (String field : data) {
            response.then().assertThat().body(key, hasKey(field));
        }
    }



    @When("I perform a GET call to the bookings endpoint with id {string}")
    public void getBookingsById(String id) throws InterruptedException {
        Thread.sleep(5000);
        response = Request.getById(BookingEndPoints.GET_BOOKING, id);
    }

    @Then("I verify that the field {string} contains {string}")
    public void verifyFieldsValue(String field, String value){
        response.then().assertThat().body(field, Matchers.equalTo(value));
    }

    @And("I perform a POST call to the create endpoint with the following data")
    public void postBooking(DataTable bookingData) throws JsonProcessingException, InterruptedException {
        Thread.sleep(5000);
        List<String> data = bookingData.transpose().asList();

        Booking booking = new Booking();
        booking.setFirstname(data.get(0));
        booking.setLastname(data.get(1));
        booking.setTotalprice((data.get(2)));
        booking.setDepositpaid(data.get(3));
        booking.setAdditionalneeds(data.get(6));

        BookingDates dates = new BookingDates();
        dates.setCheckin(data.get(4));
        dates.setCheckout(data.get(5));
        booking.setBookingdates(dates);


        ObjectMapper mapper = new ObjectMapper();
        String payload = mapper.writeValueAsString(booking);

        response = Request.post(BookingEndPoints.POST_BOOKING, payload);
    }



}

