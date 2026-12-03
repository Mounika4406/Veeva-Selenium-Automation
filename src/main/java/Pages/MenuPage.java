
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class MenuPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By menuButton = By.id("react-burger-menu-btn");
    By logoutButton = By.id("logout_sidebar_link");

    // Constructor
    public MenuPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open menu
    public void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
    }

    // Logout
    public void logout() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton));

        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }
}
