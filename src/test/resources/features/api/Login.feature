Feature: Login API

  Scenario: Get token with valid credentials
    When Login request for "swissid" is sent
    Then Status code should be 200
    Then Response contains valid token

  Scenario Outline: Get token with invalid credentials
    When Login request for "<user>" is sent
    Then Status code should be 400
    And Error message should contain "<errorMessage>"
    Examples:
    | user            | errorMessage        |
    | invalidUser     | Invalid credentials |
    | NonExistingUser | User not found      |
    | missingSecret   | Missing secret      |
    | emptyUsername   | Missing username    |