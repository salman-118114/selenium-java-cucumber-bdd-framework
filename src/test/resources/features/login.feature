@login @regression
Feature: Login to the secure area
  As a registered user
  I want to log in with my credentials
  So that I can reach the secure area and log out again

  Background:
    Given I am on the login page

  @smoke
  Scenario: Successful login with valid credentials
    When I log in with valid credentials
    Then I should land on the secure area
    And I should see the message "You logged into a secure area!"

  @smoke
  Scenario: Logging out ends the session
    Given I log in with valid credentials
    When I log out
    Then I should be back on the login page
    And I should see the message "You logged out of the secure area!"

  @negative
  Scenario Outline: Login is rejected for invalid credentials (<case>)
    When I log in with username "<username>" and password "<password>"
    Then I should stay on the login page
    And I should see the message "<message>"

    Examples:
      | case           | username | password             | message                   |
      | wrong password | tomsmith | wrongPassword        | Your password is invalid! |
      | wrong username | johndoe  | SuperSecretPassword! | Your username is invalid! |
      | empty fields   |          |                      | Your username is invalid! |
