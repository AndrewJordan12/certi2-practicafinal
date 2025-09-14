Feature: Checkout: Complete feature

  Background: User should be logged
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button

@Run
  Scenario: Verify home page is displayed after Back To Home
    And I add the "Sauce Labs Bike Light" to the cart
    And I click on the cart icon
    When I click on the checkout button
    And I fill the checkout information with
      | Jill | Valentine | 554414 |
    And I click on the continue button
    Then I click on the finish button
    And I click on the Back To Products Button
    And The home page should be displayed

