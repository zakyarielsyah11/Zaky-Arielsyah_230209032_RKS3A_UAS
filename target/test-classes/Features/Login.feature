Feature: Login Negative Test

  Scenario: Login with invalid credentials
    Given I am on the Demoblaze login page
    When I login using invalid username "Shubhamm" and password "wrongpassword"
    Then the login should fail
