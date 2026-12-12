Feature: Shopping Cart
  As a customer
  I want to add items to a cart, see an accurate total, and apply discount codes
  So that I know exactly what I will be charged before I check out

  Background:
    Given an empty cart

  @smoke @regression
  Scenario: Adding a single item to an empty cart
    When the customer adds 1 "Notebook" to the cart
    Then the cart should contain 1 "Notebook"
    And the subtotal should be $5

  @regression
  Scenario: Adding the same item twice increases its quantity
    When the customer adds 2 "Pen" to the cart
    And the customer adds 3 "Pen" to the cart
    Then the cart should contain 5 "Pen"

  @regression @negative
  Scenario: Removing an item takes it out of the cart
    Given a cart containing 2 "Notebook"
    When the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @regression
  Scenario: The total of an empty cart is zero
    Then the subtotal should be $0
    But the cart should not contain "Pen"

  @smoke @regression
  Scenario: Subtotal of a cart with mixed items
    When the customer adds 2 "Pen" to the cart
    And the customer adds 1 "Backpack" to the cart
    Then the subtotal should be $44

  @regression
  Scenario: Shipping is charged below the free-shipping threshold
    Given a cart containing 1 "Backpack"
    Then the subtotal should be $40
    And shipping should cost $5

  @smoke @regression
  Scenario: Shipping is free at or above the free-shipping threshold
    Given a cart containing 1 "Headphones"
    Then the subtotal should be $60
    And shipping should cost $0

  # --- Negative scenarios (Task 1E) ---
  # "An item that must not appear in the cart after removal" is already covered
  # above by "Removing an item takes it out of the cart".

  @negative @regression
  Scenario: Adding a quantity of zero is refused
    When the customer tries to add 0 "Pen" to the cart
    Then the cart should show the error "Quantity must be at least 1"

  @negative @regression
  Scenario: Adding an eleventh unit of the same item is refused
    Given a cart containing 10 "Pen"
    When the customer tries to add 1 "Pen" to the cart
    Then the cart should show the error "Cannot have more than 10 of \"Pen\" in the cart"

  # --- Task 2A: Background + Scenario Outline ---
  # "NONE" in the code column is not a real discount code; it is a sentinel
  # meaning "the customer applies no code at all", used for the pure
  # shipping-boundary rows below.

  @regression
  Scenario Outline: Discount codes and the free-shipping threshold
    Given a cart containing <pens> "Pen", <notebooks> "Notebook", <backpacks> "Backpack" and <headphones> "Headphones"
    When the customer applies the code "<code>"
    Then the discounted subtotal should be $<discounted subtotal>
    And shipping should cost $<shipping>
    And the cart should show the error "<error>"

    Examples:
      | pens | notebooks | backpacks | headphones | code   | discounted subtotal | shipping | error        |
      | 0    | 0         | 0         | 1          | SAVE10 | 54                   | 0        |              |
      | 2    | 3         | 2         | 0          | SAVE20 | 99                   | 0        |              |
      | 0    | 0         | 1         | 1          | SAVE20 | 80                   | 0        |              |
      | 0    | 0         | 1         | 0          | WOW10  | 40                   | 5        | Invalid code |
      | 5    | 0         | 1         | 0          | NONE   | 50                   | 0        |              |
      | 2    | 1         | 1         | 0          | NONE   | 49                   | 5        |              |

  # --- Task 2B: DataTable ---

  @smoke @regression
  Scenario: Adding several items at once using a data table
    When the customer adds these items:
      | item     | quantity |
      | Pen      | 3        |
      | Backpack | 1        |
    Then the subtotal should be $46
