package com.cinema.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.DayOfWeek;
import java.time.LocalTime;

import com.cinema.PriceCalculator;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TicketPricingSteps {

    // The system under test
    private final PriceCalculator calculator = new PriceCalculator();

    // What we remember between the steps of one scenario
    private int customerAge;
    private boolean hasStudentCard = false;   // default: no student card
    private DayOfWeek showDay;
    private LocalTime showTime;
    private double price;
    private IllegalArgumentException error;

    // ---------- Given ----------

    @Given("a customer aged {int}")
    public void aCustomerAged(int age) {
        customerAge = age;
    }

    @Given("the customer has a student card: {word}")
    public void theCustomerHasAStudentCard(String answer) {
        hasStudentCard = answer.equalsIgnoreCase("yes");
    }

    // ---------- When ----------

    @When("the customer buys a ticket for a Saturday evening show")
    public void theCustomerBuysATicketForASaturdayEveningShow() {
        buyTicket(DayOfWeek.SATURDAY, LocalTime.of(20, 0));
    }

    @When("the customer buys a ticket for a show on {word} at {word}")
    public void theCustomerBuysATicketForAShowOnAt(String day, String time) {
        buyTicket(DayOfWeek.valueOf(day.toUpperCase()), LocalTime.parse(time));
    }

    private void buyTicket(DayOfWeek day, LocalTime time) {
        showDay = day;
        showTime = time;
        try {
            price = calculator.finalPrice(customerAge, hasStudentCard, showDay, showTime);
        } catch (IllegalArgumentException e) {
            error = e;
        }
    }

    // ---------- Then ----------

    @Then("the ticket costs {double}")
    public void theTicketCosts(double expectedPrice) {
        assertNull(error, "The purchase was unexpectedly rejected");
        assertEquals(expectedPrice, price, 0.001, "Wrong ticket price for age " + customerAge);
    }

    @Then("the purchase is rejected with the message {string}")
    public void thePurchaseIsRejectedWithTheMessage(String expectedMessage) {
        assertNotNull(error, "The purchase should have been rejected, but it cost " + price);
        assertEquals(expectedMessage, error.getMessage());
    }

    @Then("the extra discount is {int}%")
    public void theExtraDiscountIs(int expectedPercent) {
        int actual = calculator.extraDiscountPercent(hasStudentCard, showDay, showTime);
        assertEquals(expectedPercent, actual,
                "Wrong discount for student card=" + hasStudentCard + ", " + showDay + " at " + showTime);
    }
}