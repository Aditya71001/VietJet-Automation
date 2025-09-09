package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import utils.ElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PassengerDetailsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private ElementUtils elementUtils;
    private static final Logger log = LogManager.getLogger(PassengerDetailsPage.class);

    // Locators
    private By femaleTitle = By.xpath("//input[@type='radio' and @value='Ms']");
    private By lastName = By.xpath("//input[@name='lastName']");
    private By firstName = By.xpath("//input[@name='firstName']");
    private By dob = By.xpath("//input[@name='dob']");
    private By phoneNumber = By.xpath("//input[@name='phoneNumber']");
    private By email = By.xpath("//input[@name='email']");
    private By nationalId = By.xpath("//input[@name='documentNumber']");
    private By continueBtn = By.xpath("//button[.//span[normalize-space(text())='Continue']]");
    private By errorMsg = By.xpath("//h5[normalize-space(text())='Please fill in all required information']");
    private By addonsContinueBtn = By.xpath("//button[.//h4[contains(text(), 'Next')]]");

    // Constructor
    public PassengerDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.elementUtils = new ElementUtils(driver);
    }

    public void waitForPassengerPage() {
    	log.info("Passenger Page Displayed");
    	elementUtils.isDisplayed(lastName);
    }

    public void fillPassengerDetails(String lName, String fName, String birthDate, String phone, String mail, String nid) {
    	log.info("Entering Passenger Details: LastName=" + lName + ", FirstName=" + fName + ", DOB=" + birthDate + ", Phone=" + phone + ", Email=" + mail + ", NationalID=" + nid);
    	elementUtils.click(femaleTitle);
    	elementUtils.sendKeys(lastName, lName);
        elementUtils.sendKeys(firstName, fName);
        elementUtils.sendKeys(dob, birthDate);
        elementUtils.sendKeys(phoneNumber, phone);
        elementUtils.sendKeys(email, mail);
        elementUtils.sendKeys(nationalId, nid);
    }

    public void leaveNameBlank(String birthDate, String phone, String mail, String nid) {
    	log.info("Entering Passenger Details: DOB=" + birthDate + ", Phone=" + phone + ", Email=" + mail + ", NationalID=" + nid);
    	elementUtils.click(femaleTitle);
        elementUtils.sendKeys(dob, birthDate);
        elementUtils.sendKeys(phoneNumber, phone);
        elementUtils.sendKeys(email, mail);
        elementUtils.sendKeys(nationalId, nid);
    }

    public void clickContinue() {
    	log.info("Clicking Continue button");
    	elementUtils.click(continueBtn);
    }

    public String getErrorMessage() {
    	log.info("Fetching error message");
        return elementUtils.getText(errorMsg);
    }

    public void skipAddons() {
    	log.info("Skipping AddOn Page");
        elementUtils.click(addonsContinueBtn);
    }
}
