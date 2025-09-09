package stepDefinitions;

import base.DriverFactory;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.FlightSearchPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static org.testng.Assert.assertTrue;

public class FlightSearchSteps {
    WebDriver driver = DriverFactory.initDriver();
    FlightSearchPage flightPage = new FlightSearchPage(driver);
    private static final Logger log = LogManager.getLogger(FlightSearchSteps.class);


    @Given("I open the VietJet Air website for FlightSearch")
    public void i_open_the_vietjet_air_website_for_flightsearch() {
    	log.info("Step: Opening VietJet Air website");
        flightPage.openWebsite();
    }

    @When("I select origin {string} and destination {string}")
    public void i_select_origin_and_destination(String origin, String destination) {
    	log.info("Step: Selecting origin: " + origin + " and destination: " + destination);
        flightPage.selectOrigin(origin);
        flightPage.selectDestination(destination);
    }

    @When("I select departure day {string} and return day {string}")
    public void i_select_departure_day_and_return_day(String depart, String ret) {
    	log.info("Step: Selecting departure date: " + depart + " and return date: " + ret);
        flightPage.selectDates(depart, ret);
    }

    @And("I click search flights")
    public void i_click_search_flights() {
    	log.info("Step: Clicking search flights button");
        flightPage.clickSearch();
    }

    @Then("I should see flight options displayed")
    public void i_should_see_flight_options_displayed() {
    	log.info("Step: Verifying flights are displayed");
        assertTrue(flightPage.areFlightsDisplayed(), "Flights not displayed");
    }

    @And("I select a departure flight and continue")
    public void i_select_a_departure_flight_and_continue() {
    	log.info("Step: Selecting departure flight and continuing");
        flightPage.selectDepartureFlight();
    }

    @And("I select a return flight and continue")
    public void i_select_a_return_flight_and_continue() {
    	log.info("Step: Selecting return flight and continuing");
        flightPage.selectReturnFlight();
    }

    @Then("I should see a flight search error message {string}")
    public void i_should_see_a_flight_search_error_message(String expectedMsg) {
    	log.info("Step: Verifying error message: " + expectedMsg);
        String actualMsg = flightPage.getErrorMessage();
        assertTrue(actualMsg.contains(expectedMsg), "Expected: " + expectedMsg + " but found: " + actualMsg);
    }
}
