Feature: Read Client Information API

  Background: Retrieve valid token
    When Login request for "swissid" is sent
    Then Status code should be 200
    Then Response contains valid token

  Scenario: Get number of client products using auth token
    When Request to fetch client information is sent
    Then Status code should be 200
    Then Response contains client products

  #TODO: other possible scenarios
  Scenario: Get client information without auth token

  Scenario: Get client information with invalid token

  Scenario: Get client information with expired token