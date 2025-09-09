@passenger
Feature: Passenger Details

  Scenario Outline: Fill passenger details with valid data
    Given I am on the Passenger Details page
    When I enter Last Name "<lastName>", First Name "<firstName>", DOB "<dob>", Phone "<phone>", Email "<email>", National ID "<nid>"
    And I click continue on passenger page
    And I skip add-ons and proceed to payment page

    Examples:
      | lastName   | firstName | dob        | phone       | email              | nid       |
      | Aditya | Singh     | 07/10/2001 | 987654321   | aditya@testmail.com | A1234567  |

  Scenario: Passenger details with missing name
    Given I am on the Passenger Details page
    When I leave Last Name and First Name blank DOB "<dob>", Phone "<phone>", Email "<email>", National ID "<nid>"
    And I click continue on passenger page
    Then I should see a passenger page error message "Please fill in all required information"
