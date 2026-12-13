package com.cinema;

/**
 * The states a booking can be in.
 *
 *   CREATED --pay()-->    PAID --use()--> USED
 *      |                    |
 *      +--cancel()--> CANCELLED <--cancel()--+
 *
 * USED and CANCELLED are final states: no further actions are allowed.
 */
public enum BookingStatus {
    CREATED,
    PAID,
    USED,
    CANCELLED
}