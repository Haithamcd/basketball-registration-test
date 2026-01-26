Feature: User Registration

  Scenario: Successful user registration
    Given user is on the registration page
    When user enters valid registration details
    And user accepts terms and conditions
    And user submits the form
    Then account should be created successfully
