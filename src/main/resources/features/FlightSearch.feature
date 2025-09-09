@flightsearch
Feature: Flight Search

  Scenario: Search flights with valid details
    Given I open the VietJet Air website for FlightSearch
    When I select origin "SGN" and destination "BMV"
    And I select departure day "21" and return day "25"
    And I click search flights
    Then I should see flight options displayed
    And I select a departure flight and continue
    And I select a return flight and continue

  Scenario: Search flights with no value for origin
    Given I open the VietJet Air website for FlightSearch
    When I select origin "" and destination "SGN"
    And I select departure day "21" and return day "25"
    And I click search flights
    Then I should see a flight search error message "Please fill in searching flight information"
