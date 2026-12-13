# Defect report DR-001: 65-year-old customers are charged the full adult price

| Field          | Value |
|----------------|-------|
| ID             | DR-001 |
| Component      | PriceCalculator.agePrice() |
| Detected by    | Cucumber scenario "A customer aged 65 pays 70.00" (ticket_pricing.feature:30) |
| Test technique | Boundary value analysis (lower boundary of the senior class) |
| Severity       | Major: wrong price charged, no workaround for the customer |
| Priority       | High: affects every customer on their 65th birthday year |
| Status         | Open |

## Steps to reproduce
Given a customer aged 65
When the customer buys a ticket for a Saturday evening show
Then the ticket costs 70.00

## Expected result
70.00 (senior price, 30% off: specification rule "65 to 120 -> senior")

## Actual result
100.00 (full adult price)
Message: "Wrong ticket price for age 65 ==> expected: <70.0> but was: <100.0>"

## Additional observations
- Age 64 (100.00) and age 90 (70.00) are correct: only the exact boundary 65 is wrong.
- The equivalence-partition test (age 90) passed, so EP alone would not have found this.

## Root cause (added after investigation)
PriceCalculator.java uses `age > SENIOR_AGE` instead of `age >= SENIOR_AGE`
(off-by-one error at the class boundary).