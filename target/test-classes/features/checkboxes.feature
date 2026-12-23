
Feature: Checkbox functionality

  Scenario: Select and deselect checkboxes
    Given the user is on the checkboxes page
    When the user selects checkbox 1
    And the user deselects checkbox 2
    Then checkbox 1 should be selected
    And checkbox 2 should not be selected
  Scenario: Verify initial checkbox states
    Given the user is on the checkboxes page
    Then checkbox 1 should not be selected
    And checkbox 2 should be selected