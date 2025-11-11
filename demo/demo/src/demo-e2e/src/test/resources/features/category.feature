Feature: Category

  Scenario Outline: Get products for categories associated to a language <lang>
    When get products request for a language <lang>
    Then return the list of products

    Examples:
    | lang |
    | "ro" |
    | "en" |
    | "fr" |

  Scenario: Get products by category
    When get products by unspecified language
    Then will return the default english languge categories