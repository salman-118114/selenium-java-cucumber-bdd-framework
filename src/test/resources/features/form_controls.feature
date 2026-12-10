@forms @regression
Feature: Form controls
  Checkboxes, dropdowns and keyboard input should respond to the user

  Scenario: Default checkbox state
    Given I open the checkboxes page
    Then checkbox 1 should be unchecked
    And checkbox 2 should be checked

  Scenario: Toggle both checkboxes
    Given I open the checkboxes page
    When I check checkbox 1
    And I uncheck checkbox 2
    Then checkbox 1 should be checked
    And checkbox 2 should be unchecked

  @smoke
  Scenario Outline: Select "<option>" from the dropdown
    Given I open the dropdown page
    When I select "<option>" from the dropdown
    Then "<option>" should be the selected option

    Examples:
      | option   |
      | Option 1 |
      | Option 2 |

  Scenario Outline: Key press "<key>" is detected
    Given I open the key presses page
    When I press the "<key>" key
    Then the key result should be "You entered: <key>"

    Examples:
      | key   |
      | A     |
      | SPACE |
