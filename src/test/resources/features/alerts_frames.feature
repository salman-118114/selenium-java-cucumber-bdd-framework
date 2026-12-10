@alerts @regression
Feature: JavaScript alerts and frames

  Background:
    Given I open the JavaScript alerts page

  @smoke
  Scenario: Accept a simple alert
    When I click "Click for JS Alert"
    And I accept the alert with text "I am a JS Alert"
    Then the alert result should be "You successfully clicked an alert"

  Scenario: Dismiss a confirm dialog
    When I click "Click for JS Confirm"
    And I dismiss the alert
    Then the alert result should be "You clicked: Cancel"

  Scenario: Answer a prompt
    When I click "Click for JS Prompt"
    And I type "Cucumber BDD" into the prompt
    Then the alert result should be "You entered: Cucumber BDD"

  @frames
  Scenario: Read text inside nested frames
    Given I open the nested frames page
    Then frame "bottom" should contain "BOTTOM"
    And frame "top/middle" should contain "MIDDLE"
