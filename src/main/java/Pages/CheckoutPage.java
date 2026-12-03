
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Customer information locators
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");

    // Overview locators
    By overviewTitle = By.className("title");
    By finishButton = By.id("finish");

    // Confirmation locator
    By confirmationMessage = By.className("complete-header");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Enter customer details
    public void enterCustomerDetails(String first, String last, String zip) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys(first);

        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName))
                .sendKeys(last);

        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode))
                .sendKeys(zip);
    }

    // Continue to overview
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton))
                .click();
    }

    // Get overview title
    public String getOverviewTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(overviewTitle))
                .getText();
    }

    // Finish order
    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton))
                .click();
    }

    // Get confirmation message
    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage))
                .getText();
    }
}
