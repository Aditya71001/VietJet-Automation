package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Duration;

public class PaymentPage {
    WebDriver driver;
    WebDriverWait wait;
    private ElementUtils elementUtils;
    private static final Logger log = LogManager.getLogger(PaymentPage.class);

    // Locators
    private By payNowBtn = By.xpath("//button[.//h4[normalize-space()='Pay now']]");
    private By cardNumberField = By.xpath("//input[@name='CardNumber']");
    private By cardHolderField = By.xpath("//input[@name='CardHolderName']");
    private By expiryField = By.xpath("//input[@name='CardExpireDate']");
    private By cvvField = By.xpath("//input[@name='CardVerificationValue']");
    private By addressField = By.xpath("//input[@name='Address']");
    private By cityField = By.xpath("//input[@name='City']");
    private By countryDropdown = By.xpath("//div[contains(@class,'MuiListItemButton-root') and .//span[normalize-space()='IN - India']]");
    private By nextBtn = By.xpath("//button[normalize-space()='Next']");
    private By errorMessage = By.xpath("//p[normalize-space()='Card number is required']");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void clickPayNow() {
    	log.info("Clicking PayNow button ");
        elementUtils.click(payNowBtn);
    }

    public void enterCardDetails(String cardNum, String name, String expiry, String cvv, String addr, String city, String country) {
    	log.info("Entering Card Details: cardNum=" + cardNum + ", Name=" + name + ", expiryDate=" + expiry + ", cvv=" + cvv + ", address=" + addr + ", city=" + city + ", country=" + country);
        elementUtils.sendKeys(cardNumberField, cardNum);
        elementUtils.sendKeys(cardHolderField, name);
        elementUtils.sendKeys(expiryField, expiry);
        elementUtils.sendKeys(cvvField, cvv);
        elementUtils.sendKeys(addressField, addr);
        elementUtils.sendKeys(cityField, city);
        elementUtils.selectByVisibleText(countryDropdown, country);
    }

    public void clickNext() {
    	log.info("Clicking Next button");
        elementUtils.click(nextBtn);
    }

    public String getErrorMessage() {
    	log.info("Displaying Error message");
        return elementUtils.getText(errorMessage);    }
}
