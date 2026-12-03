package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class Loginpage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public Loginpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    By user = By.id("user-name");
    By pass = By.id("password");
    By login = By.id("login-button");
    By errorMessage = By.cssSelector("[data-test='error']");

    // Enter username
    public void username(String username) {
        driver.findElement(user).sendKeys(username);
    }

    // Enter password
    public void password(String password) {
        driver.findElement(pass).sendKeys(password);
    }

    // Click login
    public void login2() {
        driver.findElement(login).click();
    }

    // Get current URL
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    // Get error message after it becomes visible
    public String getErrorMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).getText();
    }
}
