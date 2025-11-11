Feature: Seller

  Scenario: Create Seller - valid seller
    Given create seller request DTO
    When post request for seller
    Then created status and message returned for seller

  Scenario: Create Seller - invalid seller
    Given empty create seller dto
    When post request for seller
    Then bad request status for seller

  Scenario: Update Seller - valid data
    Given update seller dto with valid data
    When put request for seller
    Then accepted put request for seller is returned

  Scenario: Update Seller - invalid data
    Given update seller dto with invalid data
    When put request for seller
    Then bad request status for seller

  Scenario: Get Seller - seller by valid id
    When get seller by id
    Then the seller with that id is returned

  Scenario: Get Seller - seller for invalid id
    When get seller by invalid id
    Then not found status is returned for seller

  Scenario: Delete Seller - delete existent seller
    When delete seller for valid 2
    Then seller gets deleted

  Scenario: Delete Seller - delete non-existent seller
    When delete seller for invalid 0
    Then not found seller status is returned