
Feature: Nested Frames functionality

  Scenario: Switch to the left nested frame
    Given the user is on the frames page
    When the user opens nested frames
    And the user switches to the left nested frame
    Then the frame should display "LEFT"

  Scenario: Switch to the bottom frame
    Given the user is on the frames page
    When the user opens nested frames
    And the user switches to the bottom frame
    Then the frame should display "BOTTOM"
   
  Scenario: Switch to the middle nested frame
    Given the user is on the frames page
    When the user opens nested frames
    And the user switches to the middle nested frame
    Then the frame should display "MIDDLE"

  Scenario: Return to the main page from nested frames
    Given the user is on the frames page
    When the user opens nested frames
    And the user switches to the left nested frame
    And the user returns to the main content
    Then the current URL should contain "/nested_frames"  