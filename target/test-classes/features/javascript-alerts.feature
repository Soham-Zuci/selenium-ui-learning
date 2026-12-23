Feature: JavaScript Alerts functionality

  Scenario: Accept JavaScript alert
    Given the user is on the JavaScript alerts page
    When the user clicks the JavaScript alert button
    And the user verifies the alert text
    And the user accepts the alert
    Then the alert result should be "You successfully clicked an alert"

  Scenario: Accept JavaScript confirmation
    Given the user is on the JavaScript alerts page
    When the user clicks the JavaScript confirm button
    And the user verifies the confirm text
    And the user accepts the alert
    Then the alert result should be "You clicked: Ok"

  Scenario: Dismiss JavaScript confirmation
    Given the user is on the JavaScript alerts page
    When the user clicks the JavaScript confirm button
    And the user verifies the confirm text
    And the user dismisses the alert
    Then the alert result should be "You clicked: Cancel"

  Scenario: Enter text into JavaScript prompt
    Given the user is on the JavaScript alerts page
    When the user clicks the JavaScript prompt button
    And the user verifies the prompt text
    And the user enters "Captain" into the prompt and accepts it
    Then the alert result should be "You entered: Captain"

  Scenario: Dismiss JavaScript prompt
    Given the user is on the JavaScript alerts page
    When the user clicks the JavaScript prompt button
    And the user verifies the prompt text
    And the user dismisses the alert
    Then the alert result should be "You entered: null"