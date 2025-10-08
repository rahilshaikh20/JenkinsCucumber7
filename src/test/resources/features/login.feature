Feature: Login feature
  Background:
    Given User is already authenticated

  Scenario: Successful login
    Given user is on login page
    When user enters valid credentials
    Then user should see the dashboard

  Scenario: Successful logout
    But user clicks on logout
    And user hits enter
    Then user is logged out
