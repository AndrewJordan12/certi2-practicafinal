Feature: Checkout: Your Information feature

  Background: User should be logged
    Given I am in sauce demo web page
    When I set the user name text box with "standard_user"
    And I set the password text box with "secret_sauce"
    And I click on the login button


    Scenario Outline: User can't continue with invalid credentials
      Given The home page should be displayed
      And I add the "Sauce Labs Backpack" to the cart
      And I click on the cart icon
      When I click on the checkout button
      And I fill the checkout information with
        | <firstname> | <lastname> | <zipcode> |
      And I click on the continue button
      Then Checkout:Overview shouldn't be displayed
      Examples:
        | firstname | lastname | zipcode |
        | @#        | @#       | @#      |
        | .         | .        | .       |
        | 0         | 0        | 0       |
        | /         | /        | /       |


  Scenario Outline: User can't continue with blank credentials
    Given The home page should be displayed
    And I add the "Sauce Labs Backpack" to the cart
    And I click on the cart icon
    When I click on the checkout button
    And I fill the checkout information with
      | <firstname> | <lastname> | <zipcode> |
    And I click on the continue button
    Then An error message that says <error> should be displayed
    Examples:
      | firstname | lastname | zipcode | error                          |
      |           | Kennedy  | 20001   | Error: First Name is required  |
      | Leon      |          | 20001   | Error: Last Name is required   |
      | Leon      | Kennedy  |         | Error: Postal Code is required |
      |           |          |         | Error: First Name is required  |
