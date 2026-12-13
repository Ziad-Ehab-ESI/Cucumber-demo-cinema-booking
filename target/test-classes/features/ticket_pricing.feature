@pricing
Feature: Ticket pricing by age
  As a cinema customer
  I want to pay a price that matches my age group
  So that children and seniors get the discount they were promised

  Age groups (from the specification):
    below 0   -> invalid
    0 - 12    -> child,  50% off  -> 50.00
    13 - 64   -> adult,  full     -> 100.00
    65 - 120  -> senior, 30% off  -> 70.00
    above 120 -> invalid

  Scenario Outline: A customer aged <age> pays <price>
    Given a customer aged <age>
    When the customer buys a ticket for a Saturday evening show
    Then the ticket costs <price>

    @ep @smoke
    Examples: Equivalence partitioning - one representative value per valid class
      | age | price  | class  |
      | 6   | 50.00  | child  |
      | 30  | 100.00 | adult  |
      | 90  | 70.00  | senior |
      
    @bva
	Examples: Boundary value analysis - both edges of every valid class
      | age | price  | boundary          |
      | 0   | 50.00  | lowest valid age  |
      | 12  | 50.00  | last child age    |
      | 13  | 100.00 | first adult age   |
      | 64  | 100.00 | last adult age    |
      | 65  | 70.00  | first senior age  |
      | 120 | 70.00  | highest valid age |

  Scenario Outline: Age <age> is rejected as invalid
    Given a customer aged <age>
    When the customer buys a ticket for a Saturday evening show
    Then the purchase is rejected with the message "Invalid age: <age>"

    Examples: Invalid classes - a representative value and the boundary of each
      | age | partition                    |
      | -5  | below 0, representative      |
      | -1  | below 0, boundary            |
      | 121 | above 120, boundary          |
      | 150 | above 120, representative    |