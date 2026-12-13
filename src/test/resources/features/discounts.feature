Feature: Extra discounts
  As a cinema customer
  I want student and matinee discounts to be applied correctly
  So that I never pay more than the advertised price

  Rules (from the specification):
    student card AND weekday (Monday-Friday) -> 20% off
    matinee (show starts before 17:00)       -> 10% off
    both together are capped at 25% off

  The customer is always an adult (age 30), so the age rule gives
  the full price of 100 and only the discount rules are tested here.

  Scenario Outline: <rule>: student card <student card>, <day> at <time> gives <discount>% off
    Given a customer aged 30
    And the customer has a student card: <student card>
    When the customer buys a ticket for a show on <day> at <time>
    Then the extra discount is <discount>%
    And the ticket costs <price>

    Examples: Decision table - every combination of the 3 conditions
      | rule | student card | day      | time  | weekday? | matinee? | discount | price  |
      | R1   | yes          | Monday   | 14:00 | Y        | Y        | 25       | 75.00  |
      | R2   | yes          | Monday   | 20:00 | Y        | N        | 20       | 80.00  |
      | R3   | yes          | Saturday | 14:00 | N        | Y        | 10       | 90.00  |
      | R4   | yes          | Saturday | 20:00 | N        | N        | 0        | 100.00 |
      | R5   | no           | Monday   | 14:00 | Y        | Y        | 10       | 90.00  |
      | R6   | no           | Monday   | 20:00 | Y        | N        | 0        | 100.00 |
      | R7   | no           | Saturday | 14:00 | N        | Y        | 10       | 90.00  |
      | R8   | no           | Saturday | 20:00 | N        | N        | 0        | 100.00 |