package com.cinema;

/**
 * A booking for one seat. Its lifecycle follows the state diagram
 * described in {@link BookingStatus}.
 */
public class Booking {

    private final String seat;
    private final double price;
    private BookingStatus status = BookingStatus.CREATED;

    public BookingStatus getStatus() {
        return status;
    }

    public String getSeat() {
        return seat;
    }

    public double getPrice() {
        return price;
    }

    public Booking(String seat, double price) {
        if (seat == null || seat.isBlank()) {
            throw new IllegalArgumentException("A booking needs a seat");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        this.seat = seat;
        this.price = price;
    }

    /** CREATED -> PAID */
    public void pay() {
        requireStatus("pay for", BookingStatus.CREATED);
        status = BookingStatus.PAID;
    }

    /** PAID -> USED (the ticket is scanned at the entrance) */
    public void use() {
        requireStatus("use", BookingStatus.PAID);
        status = BookingStatus.USED;
    }

    /** CREATED or PAID -> CANCELLED */
    public void cancel() {
        requireStatus("cancel", BookingStatus.CREATED, BookingStatus.PAID);
        status = BookingStatus.CANCELLED;
    }

    private void requireStatus(String action, BookingStatus... allowed) {
        for (BookingStatus s : allowed) {
            if (status == s) {
                return;
            }
        }
        throw new IllegalStateException("Cannot " + action + " a booking that is " + status);
    }
}