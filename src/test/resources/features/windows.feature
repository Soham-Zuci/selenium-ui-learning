Feature: Multiple Windows functionality

  Scenario: Open and switch to a new browser window
    Given the user is on the windows page
    When the user opens a new browser window
    Then the new window title should be "New Window"
    And exactly two browser windows should be open
    When the user switches back to the parent window
    Then the parent window URL should contain "/windows"