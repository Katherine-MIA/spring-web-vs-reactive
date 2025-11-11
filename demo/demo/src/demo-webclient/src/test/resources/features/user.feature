Feature: User

  Scenario: Get User - user by valid id
    When get user by id 6
    Then the user with that id is returned