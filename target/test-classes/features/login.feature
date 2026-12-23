
Feature: Login functionality

  Scenario: Login with valid credentials
    Given the user is on the login page
    When the user enters valid username and password
    And the user clicks the login button
    Then the user should see the successful login message
