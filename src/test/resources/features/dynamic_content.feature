@dynamic @regression
Feature: Dynamic content and DOM changes
  Elements that load late or are added at runtime must be handled with explicit waits

  Scenario Outline: Content appears after loading (example <example>)
    Given I open dynamic loading example <example>
    When I click Start
    Then I should eventually see "Hello World!"

    Examples:
      | example |
      | 1       |
      | 2       |

  Scenario: Add and remove elements at runtime
    Given I open the add and remove elements page
    When I add 3 elements
    And I delete 1 element
    Then 2 delete buttons should remain
