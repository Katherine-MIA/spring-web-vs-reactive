Feature: User

  Scenario: Get User - user by valid id
    When get user by id
    Then the user with that id is returned

  Scenario: Get User - user for invalid id
    When get user by invalid id
    Then an exception is returned

  Scenario: Create User - valid user
    Given create user request DTO
    When post request for user
    Then created status code is returned

  Scenario: Create User - invalid user
    Given empty create user dto
    When post request for user
    Then error status is returned

  Scenario: Update User - valid data
    Given update dto with valid data
    When put request for user
    Then accepted status is returned

  Scenario: Update User - invalid data
    Given update dto with invalid data
    When put request for user
    Then error status is returned

  Scenario: Delete User - delete existent user
    When delete user for valid id
    Then user gets deleted

  Scenario: Delete User - delete non-existent user
    When delete user for invalid id
    Then not found status is returned