@tables @regression
Feature: Sortable data table

  Background:
    Given I open the tables page

  Scenario: Sort users by last name
    When I sort the table by "Last Name"
    Then the "last-name" column should be sorted ascending

  Scenario: Look up amounts due with a data table
    Then the amounts due should be:
      | first name | last name | due     |
      | John       | Smith     | $50.00  |
      | Frank      | Bach      | $51.00  |
      | Jason      | Doe       | $100.00 |
      | Tim        | Conway    | $50.00  |
