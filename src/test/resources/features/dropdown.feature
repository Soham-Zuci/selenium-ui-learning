
Feature: Dropdown functionality

  Scenario: Select an option using visible text
    Given the user is on the dropdown page
    When the user selects "Option 1" using visible text
    Then the selected dropdown option should be "Option 1"

  Scenario: Select an option using value
    Given the user is on the dropdown page
    When the user selects an option using value "2"
    Then the selected dropdown option should be "Option 2"

  Scenario: Select an option using index
    Given the user is on the dropdown page
    When the user selects an option using index 1
    Then the selected dropdown option should be "Option 1"

  Scenario: Verify dropdown supports single selection
    Given the user is on the dropdown page
    Then the dropdown should not support multiple selections

  Scenario: Verify all available dropdown options
    Given the user is on the dropdown page
    Then the dropdown should contain all available options  
