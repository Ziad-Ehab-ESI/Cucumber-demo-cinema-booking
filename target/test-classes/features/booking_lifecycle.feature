Feature: Booking lifecycle
  As a cinema
  I want bookings to move only through allowed states
  So that nobody can enter with an unpaid ticket or use a ticket twice

  State diagram (from the specification):
    CREATED --pay--> PAID --use--> USED
    CREATED --cancel--> CANCELLED
    PAID    --cancel--> CANCELLED
    USED and CANCELLED are final states.

  Background:
    Given a new booking for seat "F7" at a price of 100.00

  Scenario: Happy path - a booking is paid and then used at the entrance
    Then the booking status is CREATED
    When the action "pay" is performed
    Then the booking status is PAID
    When the action "use" is performed
    Then the booking status is USED

  Scenario Outline: Valid transition - <action> in state <start> leads to <end>
    Given the booking is in state <start>
    When the action "<action>" is performed
    Then the booking status is <end>

    Examples: Every arrow in the state diagram
      | start   | action | end       |
      | CREATED | pay    | PAID      |
      | CREATED | cancel | CANCELLED |
      | PAID    | use    | USED      |
      | PAID    | cancel | CANCELLED |

  Scenario Outline: Invalid transition - <action> is refused in state <start>
    Given the booking is in state <start>
    When the action "<action>" is performed
    Then the action is refused with the message "<message>"
    And the booking status is still <start>

    Examples: Every empty cell in the state table
      | start     | action | message                                    |
      | CREATED   | use    | Cannot use a booking that is CREATED       |
      | PAID      | pay    | Cannot pay for a booking that is PAID      |
      | USED      | pay    | Cannot pay for a booking that is USED      |
      | USED      | use    | Cannot use a booking that is USED          |
      | USED      | cancel | Cannot cancel a booking that is USED       |
      | CANCELLED | pay    | Cannot pay for a booking that is CANCELLED |
      | CANCELLED | use    | Cannot use a booking that is CANCELLED     |
      | CANCELLED | cancel | Cannot cancel a booking that is CANCELLED  |
