Feature: login
  @smoke0
  Scenario: Valid login
    //Given User navigate to VRSMS public portal
    When user enter valid email and password
    And user checks terms and condition
    And clicks on continue
    Then user is successfully logged in
@smoke0
  Scenario Outline: Validating invalid error message
    Then user enters "<email>" and "<password>" and verify the "<errorMessage>"
    Examples:
      | email | password | errorMessage |
      | admin@gmail.com |passsss11   |Invalid email or password|
      | admxyz@gmail.com  |Aynq0xn9   |Invalid email or password|