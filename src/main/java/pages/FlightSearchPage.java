package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import utils.ElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FlightSearchPage {
	private WebDriver driver;
    private WebDriverWait wait;
    private ElementUtils elementUtils;
	private static final Logger log = LogManager.getLogger(FlightSearchPage.class);
    

    // Locators
    private By acceptCookies = By.xpath("//button//h5[text()='Accept']");
    private By fromField = By.xpath("//div[contains(@class, 'MuiFormControl-root')][.//label[normalize-space()='From']]//input[@type='text']");
    private By toField = By.xpath("//div[contains(@class, 'MuiFormControl-root')][.//label[normalize-space()='To']]//input[@type='text']");
    private By dropdownOptions = By.xpath("//label[text()='From']/following-sibling::div//input");
    private By departureDate = By.xpath("//p[normalize-space(text())='Departure date']");
    private By returnDate = By.xpath("//p[normalize-space(text())='Return Date']");
    private By calendarDays = By.xpath("//button[contains(@class,'rdrDay') and not(contains(@class,'rdrDayDisabled'))]"); // active days 
    private By searchBtn = By.xpath("//button[.//span[normalize-space(text())=\"Let's go\"]]");
    private By adPopupClose = By.xpath("//button[@aria-label='close']");
    private By flightsList = By.xpath("//div[@class='MuiBox-root jss1517']");
    private By firstDepartureFlight = By.xpath("(//div[@class='jss2177']//div[@class='jss2156']    [normalize-space(p[1])='11.01' and normalize-space(p[2])='USD'])[1]");
    private By firstReturnFlight = By.xpath("(//div[@class='jss5593']    [normalize-space(p[1])='68' and normalize-space(p[2])='USD'])[1]");
    private By continueBtn = By.xpath("//button[.//span[normalize-space(text())='Continue']]");
    private By errorMsg = By.xpath("//h5[normalize-space(text())='Please fill in searching flight information']");

    // Constructor
    public FlightSearchPage(WebDriver driver) {
        this.driver = driver;
        this.elementUtils = new ElementUtils(driver);  
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openWebsite() {
    	log.info("Opening VietJet Air website");
        driver.get("https://www.vietjetair.com/en");
        elementUtils.click(acceptCookies);
        log.info("Accepted cookies successfully");
        elementUtils.isDisplayed(fromField);
    }

    //Origin
    public void selectOrigin(String origin) {
    	log.info("Selecting origin: " + origin);
        if (origin == null || origin.trim().isEmpty()) {
        	log.warn("Origin left blank, skipping selection...");
            return;
        }
        WebElement from = wait.until(ExpectedConditions.elementToBeClickable(fromField));
        from.clear();
        from.sendKeys(origin);
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(dropdownOptions, 0));
        List<WebElement> options = driver.findElements(dropdownOptions);
        for (WebElement opt : options) {
        	log.info("Dropdown option: " + opt.getText());
            if (opt.getText().contains(origin)) {
                opt.click();
                log.info("Selected: " + opt.getText());
                break;
            }
        }
    }

    // Destination
    public void selectDestination(String destination) {
    	log.info("Selecting destination: " + destination);
        WebElement to = driver.findElement(toField);
        to.sendKeys(destination);
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownOptions));
        List<WebElement> options = driver.findElements(dropdownOptions);
        for (WebElement opt : options) {
            if (opt.getText().equalsIgnoreCase(destination)) {
                opt.click();
                break;
            }
        }
    }


    // Select departure & return from calendar
    public void selectDates(String departDay, String returnDay) {
    	log.info("Selecting departdate: " + departDay + "Selecting returndate: " + returnDay);
        // Departure
        driver.findElement(departureDate).click();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(calendarDays));
        for (WebElement day : driver.findElements(calendarDays)) {
            if (day.getText().equals(departDay)) {
                day.click();
                break;
            }
        }

        // Return
        driver.findElement(returnDate).click();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(calendarDays));
        for (WebElement day : driver.findElements(calendarDays)) {
            if (day.getText().equals(returnDay)) {
                day.click();
                break;
            }
        }
    }

    public void clickSearch() {
        log.info("Clicking on search button and handling popup if any");
        elementUtils.clickAndHandlePopup(searchBtn, adPopupClose);
    }


    public boolean areFlightsDisplayed() {
    	log.info("checking whether flights are displayed");
    	return elementUtils.isElementVisible(flightsList);
    }

    public void selectDepartureFlight() {
    	log.info("Selecting first available departure flight");
    	wait.until(ExpectedConditions.elementToBeClickable(firstDepartureFlight)).click();
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();;
    }

    public void selectReturnFlight() {
    	log.info("Selecting first available return flight");
    	elementUtils.clickAndWait(firstReturnFlight, continueBtn);
        elementUtils.click(continueBtn);
    }

    public String getErrorMessage() {
    	log.info("Error message");
    	return elementUtils.getText(errorMsg);
    }
}
