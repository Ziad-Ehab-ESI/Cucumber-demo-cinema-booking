package com.cinema;

import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 * Calculates cinema ticket prices.
 *
 * Business rules (this is the specification our tests check against):
 *
 * 1. The base price of a ticket is 100.
 *
 * 2. Age-based price:
 *      age below 0 or above 120 -> invalid, rejected with an error
 *      0  to 12                 -> child,  50% off
 *      13 to 64                 -> adult,  full price
 *      65 to 120                -> senior, 30% off
 *
 * 3. Extra discounts, applied on top of the age-based price:
 *      student card AND weekday (Monday-Friday) -> 20% off
 *      matinee (show starts before 17:00)       -> 10% off
 *      both together are capped at 25% off
 */
public class PriceCalculator {

    public static final double BASE_PRICE = 100.0;

    private static final int MIN_AGE = 0;
    private static final int MAX_AGE = 120;
    private static final int MAX_CHILD_AGE = 12;
    private static final int SENIOR_AGE = 65;

    private static final int STUDENT_DISCOUNT = 20;
    private static final int MATINEE_DISCOUNT = 10;
    private static final int MAX_EXTRA_DISCOUNT = 25;
    private static final LocalTime MATINEE_CUTOFF = LocalTime.of(17, 0);

    /** Rule 2: the price after the age-based discount only. */
    public double agePrice(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException("Invalid age: " + age);
        }
        if (age <= MAX_CHILD_AGE) {
            return BASE_PRICE * 0.5;
        }
        if (age > SENIOR_AGE) {	// should be  age >= SENIOR_AGE
            return BASE_PRICE * 0.7;
        }
        return BASE_PRICE;
    }

    /** Rule 3: the extra discount in percent (0 to 25). */
    public int extraDiscountPercent(boolean hasStudentCard, DayOfWeek day, LocalTime showTime) {
        int discount = 0;
        if (hasStudentCard && isWeekday(day)) {
            discount += STUDENT_DISCOUNT;
        }
        if (showTime.isBefore(MATINEE_CUTOFF)) {
            discount += MATINEE_DISCOUNT;
        }
        return Math.min(discount, MAX_EXTRA_DISCOUNT);
    }

    /** Rules 2 + 3 together: what the customer actually pays, rounded to 2 decimals. */
    public double finalPrice(int age, boolean hasStudentCard, DayOfWeek day, LocalTime showTime) {
        double price = agePrice(age) * (100 - extraDiscountPercent(hasStudentCard, day, showTime)) / 100.0;
        return Math.round(price * 100) / 100.0;
    }

    private boolean isWeekday(DayOfWeek day) {
        return day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY;
    }
}