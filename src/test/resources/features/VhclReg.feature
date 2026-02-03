Feature: vehicle Registration flow

  Background:
    Given User navigate to VRSMS public portal
    When user enter valid email and password
    And user checks terms and condition
    And clicks on continue
    Then user is successfully logged in

    @smoke1
  Scenario: Vehicle registration end to end flow
    Given user is on VRMS to register a new vehicle
    When user enter all vehicle information
    And user makes payment
    And user schedule for inspection