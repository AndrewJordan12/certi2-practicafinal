Feature: Cart
  Background: User should be logged
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button


  Scenario: User can't  checkout without purchasing
    Given The home page should be displayed
    And I click on the cart icon
    When I click on the checkout button
    Then Checkout:Your Information shouldn't be displayed
