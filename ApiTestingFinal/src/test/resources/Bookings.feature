Feature: Bookings endpoint

  Background: Bookings endpoints should allow to get, put, post and delete



  Scenario: /booking/{id} with a valid id should return an specific booking
    Given I perform a GET call to the bookings endpoint with id "1462"
    Then I verify that the status code is 200
    And I verify that the following fields are present inside "$"
      | firstname | lastname | totalprice | depositpaid | bookingdates | additionalneeds |
    And I verify that the field "firstname" contains "Leon"
    And I verify that the field "lastname" contains "Kennedy"
    And I verify that the field "bookingdates.checkin" contains "2018-01-01"
    And I verify that the field "bookingdates.checkout" contains "2019-01-01"
    And I verify that the field "additionalneeds" contains "Magnum ammo"


  Scenario: /booking/{id} with a invalid id should return 404 abd request
    Given I perform a GET call to the bookings endpoint with id "100000"
    Then I verify that the status code is 404


  Scenario Outline: /booking should create a new booking with valid data
    Given I perform a POST call to the create endpoint with the following data
      | <firstname> | <lastname> | <totalprice> | <depositpaid> | <checkin> | <checkout> | <additionalneeds> |
    Then I verify that the status code is 200
    And I verify that the field "booking.firstname" contains "<firstname>"
    And I verify that the field "booking.lastname" contains "<lastname>"
    And I verify that the field "booking.bookingdates.checkin" contains "<checkin>"
    And I verify that the field "booking.bookingdates.checkout" contains "<checkout>"
    And I verify that the field "booking.additionalneeds" contains "<additionalneeds>"
    Examples:
      | firstname | lastname | totalprice | depositpaid | checkin    | checkout   | additionalneeds |
      | Leon      | Kennedy  | 111        | true        | 2018-01-01 | 2019-01-01 | Magnum ammo     |
      | Ada       | Wong     | 111        | true        | 2018-01-01 | 2019-01-01 | Magnum ammo     |




  Scenario Outline: /booking should return 404 bad request when trying to Post with invalid data
    Given I perform a POST call to the create endpoint with the following data
      | <firstname> | <lastname> | <totalprice> | <depositpaid> | <checkin> | <checkout> | <additionalneeds> |
    Then I verify that the status code is 400
    Examples:
      | firstname | lastname | totalprice | depositpaid | checkin | checkout | additionalneeds |
      | true      | true     | hi         | hi          | true    | true     | true            |
      | 0         | 0        | true       | 0           | 0       | 0        | 0               |


  Scenario Outline: /booking should create a new booking with blank data
    Given I perform a POST call to the create endpoint with the following data
      | <firstname> | <lastname> | <totalprice> | <depositpaid> | <checkin> | <checkout> | <additionalneeds> |
    Then I verify that the status code is 400
    Examples:
      | firstname | lastname | totalprice | depositpaid | checkin    | checkout   | additionalneeds |
      |           | Kennedy  | 111        | true        | 2018-01-01 | 2019-01-01 | Magnum ammo     |
      | Leon      |          | 111        | true        | 2018-01-01 | 2019-01-01 | Magnum ammo     |
      | Leon      | Kennedy  |            | true        | 2018-01-01 | 2019-01-01 | Magnum ammo     |
      | Leon      | Kennedy  | 111        |             | 2018-01-01 | 2019-01-01 | Magnum ammo     |
      | Leon      | Kennedy  | 111        | true        |            |            | Magnum ammo     |
      | Leon      | Kennedy  | 111        | true        | 2018-01-01 |            |                 |
      |           |          |            |             |            |            |                 |




