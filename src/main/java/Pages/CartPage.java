
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By cartTitle = By.className("title");
    By productName = By.className("inventory_item_name");
    By productQuantity = By.className("cart_quantity");
    By checkoutButton = By.id("checkout");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Get cart title
    public String getCartTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartTitle))
                .getText();
    }

    // Get product name
    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName))
                .getText();
    }

    // Get quantity
    public String getQuantity() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productQuantity))
                .getText();
    }

    // Click checkout
    public void clickCheckout() {

        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();

        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
    }
}
