Feature: Checkout: Overview feature

  Background: User should be logged
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button


  Scenario: Verify product added to cart is displayed in Overview
    Given The home page should be displayed
    And I add the "Sauce Labs Bike Light" to the cart
    And I click on the cart icon
    When I click on the checkout button
    And I fill the checkout information with
      | Ada | Wong | 09301998 |
    And I click on the continue button
    Then I verify "Sauce Labs Bike Light" is displayed

