Feature: Comment

  Scenario: Create Comment - valid comment
    Given create comment with user 7, product 7, parent comment 0
    When post request for comment
    Then created status and message returned for comment

  Scenario: Create Comment - empty comment
    Given create comment with empty message
    When post request for comment
    Then bad request status for comment

  Scenario Outline: Create Comment - invalid references
    Given create comment with user <userId>, product <productId>, parent comment <parentCommentId>
    Then post request for comment
    Then not found status response for comment

    Examples:
    | userId | productId | parentCommentId |
    |0       |7          |0                |
    |7       |0          |0                |
    |7       |7          |7                |

  Scenario: Create Comment - invalid user id
    Given create comment with user 0, product 7, parent comment 0
    When post request for comment
    Then not found response for user

  Scenario: Update Comment - valid data
    Given update comment dto with valid data
    When put request for comment 2
    Then accepted put request for comment is returned

  Scenario: Update Comment - invalid data
    Given update comment dto with empty message
    When put request for comment 2
    Then bad request status for comment

  Scenario: Get Comment - comment by valid id
    When get comment by id 2
    Then the comment with id 2 is returned

  Scenario: Get Comment - comment for invalid id
    When get comment by id 0
    Then not found status response for comment

  Scenario: Delete Comment - delete existent comment
    When delete comment for id 2
    Then comment gets deleted

  Scenario: Delete Comment - delete non-existent comment
    When delete comment for id 0
    Then not found status response for comment