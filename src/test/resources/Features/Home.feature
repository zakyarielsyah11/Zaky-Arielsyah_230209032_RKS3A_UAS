Feature: Home Page Navigation

  Scenario: User opens homepage
    Given I launch the Demoblaze website
    Then I should see the homepage loaded successfully

  Scenario: User navigates to Laptops category
    Given I launch the Demoblaze website
    When I navigate to the "Laptops" section
    Then I should see the "Laptops" category displayed
