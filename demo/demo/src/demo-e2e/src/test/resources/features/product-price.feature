Feature: Product Price

  Scenario: Create Product Price - valid product price
    Given create product price with seller 2, product 7
    When post request for product price
    Then created status and message returned for product price

  Scenario: Create Product Price - invalid product price
    Given create product price with negative price
    When post request for product price
    Then bad request status for product price

  Scenario Outline: Create Product Price - invalid references
    Given create product price with seller <sellerId>, product <productId>
    Then post request for product price
    Then not found status response for product price

    Examples:
      | sellerId | productId |
      |0         |7          |
      |2         |0          |

  Scenario: Update Product Price - valid data
    Given update product price dto with valid data
    When put request for product price 1
    Then accepted put request for product price is returned

  Scenario: Update Product Price - invalid data
    Given update product price dto with negative price
    When put request for product price 1
    Then bad request status for product price

  Scenario: Get Product Price - product price by valid id
    When get product price by id 1
    Then the product price with id 1 is returned

  Scenario: Get Product Price - product price for invalid id
    When get product price by id 0
    Then not found status response for product price

  Scenario: Delete Product Price - delete existent product price
    When delete product price for id 2
    Then product price gets deleted

  Scenario: Delete Product Price - delete non-existent product price
    When delete product price for id 0
    Then not found status response for product price