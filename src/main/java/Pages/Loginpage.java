package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

    WebDriver driver;

    public Loginpage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By user = By.id("user-name");
    By pass = By.id("password");
    By login = By.id("login-button");
    By errorMessage = By.cssSelector("[data-test='error']");

    // Actions
    public void username(String username) {
        driver.findElement(user).sendKeys(username);
    }

    public void password(String password) {
        driver.findElement(pass).sendKeys(password);
    }

    public void login2() {
        driver.findElement(login).click();
    }

    // Validation support methods
    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public void clearFields() {
        driver.findElement(user).clear();
        driver.findElement(pass).clear();
    }
}