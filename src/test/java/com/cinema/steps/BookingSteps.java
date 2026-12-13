package com.cinema.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.cinema.Booking;
import com.cinema.BookingStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookingSteps {

    // The system under test
    private Booking booking;

    // The error thrown by the last action, if any
    private IllegalStateException error;

    // ---------- Given ----------

    @Given("a new booking for seat {string} at a price of {double}")
    public void aNewBookingForSeatAtAPriceOf(String seat, double price) {
        booking = new Booking(seat, price);
    }

    @Given("the booking is in state {word}")
    public void theBookingIsInState(String state) {
        // Reach the state only through valid public actions (black-box)
        switch (BookingStatus.valueOf(state)) {
            case CREATED -> { }                                  // a new booking is already CREATED
            case PAID -> booking.pay();
            case USED -> { booking.pay(); booking.use(); }
            case CANCELLED -> booking.cancel();
        }
        assertEquals(BookingStatus.valueOf(state), booking.getStatus(), "Test setup failed");
    }

    // ---------- When ----------

    @When("the action {string} is performed")
    public void theActionIsPerformed(String action) {
        error = null;
        try {
            switch (action) {
                case "pay" -> booking.pay();
                case "use" -> booking.use();
                case "cancel" -> booking.cancel();
                default -> throw new IllegalArgumentException("Unknown action in feature file: " + action);
            }
        } catch (IllegalStateException e) {
            error = e;
        }
    }

    // ---------- Then ----------

    @Then("the booking status is {word}")
    public void theBookingStatusIs(String expectedState) {
        assertNull(error, "The action was unexpectedly refused");
        assertEquals(BookingStatus.valueOf(expectedState), booking.getStatus());
    }

    @Then("the action is refused with the message {string}")
    public void theActionIsRefusedWithTheMessage(String expectedMessage) {
        assertNotNull(error, "The action should have been refused, but the booking is now " + booking.getStatus());
        assertEquals(expectedMessage, error.getMessage());
    }

    @Then("the booking status is still {word}")
    public void theBookingStatusIsStill(String expectedState) {
        assertEquals(BookingStatus.valueOf(expectedState), booking.getStatus(),
                "A refused action must not change the state");
    }
}