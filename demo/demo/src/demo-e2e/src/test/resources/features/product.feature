Feature: Product

  Scenario: Create Product - valid product
    Given create product request DTO
    When post request for product
    Then created status and message returned for product

  Scenario: Create Product - invalid product
    Given empty create product dto
    When post request for product
    Then bad request status for product

  Scenario: Update Product - valid data
    Given update product dto with valid data
    When put request for product
    Then accepted put request for product is returned

  Scenario: Update Product - invalid data
    Given update product dto with invalid data
    When put request for product
    Then bad request status for product

  Scenario: Get Product - product by valid id
    When get product by id
    Then the product with that id is returned

  Scenario: Get Product - product for invalid id
    When get product by invalid id
    Then not found status is returned for product

  Scenario: Delete Product - delete existent product
    When delete product for valid id
    Then product gets deleted

  Scenario: Delete Product - delete non-existent product
    When delete product for invalid id
    Then not found product status is returned