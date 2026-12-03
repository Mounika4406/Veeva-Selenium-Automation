
package test;

import Pages.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.TimeoutException;

import java.time.Duration;

public class EndToEndTest {

    // Sleep method
    public static void pause() {

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    // Handle JavaScript alert
    public static void handleAlert(WebDriver driver) {

        try {

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(3));

            Alert alert = wait.until(
                    ExpectedConditions.alertIsPresent()
            );

            System.out.println("Alert message: " + alert.getText());

            // Dismiss alert
            alert.dismiss();

            System.out.println("PASS: Alert handled successfully");

        } catch (TimeoutException e) {

            System.out.println("No JavaScript alert appeared");
        }
    }

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        try {

            // STEP 1: Open website
            driver.get("https://www.saucedemo.com/");

            System.out.println("Website opened successfully");
            pause();

            // STEP 2: Login
            Loginpage lp = new Loginpage(driver);

            lp.username("standard_user");
            pause();

            lp.password("secret_sauce");
            pause();

            lp.login2();
            pause();

            System.out.println("PASS: Login successful");

            // STEP 3: Products page
            ProductsPage pp = new ProductsPage(driver);

            if (pp.getPageTitle().equals("Products")) {

                System.out.println("PASS: Products page displayed");

            } else {

                throw new AssertionError("Products page validation failed");
            }

            pause();

            // Add product to cart
            pp.addProductToCart();
            pause();

            if (pp.getCartCount().equals("1")) {

                System.out.println("PASS: Product added to cart");

            } else {

                throw new AssertionError("Cart count validation failed");
            }

            // STEP 4: Open cart
            pp.openCart();
            pause();

            CartPage cp = new CartPage(driver);

            if (cp.getCartTitle().equals("Your Cart")) {

                System.out.println("PASS: Cart page displayed");

            } else {

                throw new AssertionError("Cart page validation failed");
            }

            if (cp.getProductName().equals("Sauce Labs Backpack")) {

                System.out.println("PASS: Correct product in cart");

            } else {

                throw new AssertionError("Product validation failed");
            }

            if (cp.getQuantity().equals("1")) {

                System.out.println("PASS: Quantity validated");

            } else {

                throw new AssertionError("Quantity validation failed");
            }

            pause();

            // STEP 5: Checkout
            cp.clickCheckout();
            pause();

            CheckoutPage checkout = new CheckoutPage(driver);

            checkout.enterCustomerDetails(
                    "Mounika",
                    "Test",
                    "533001"
            );

            pause();

            System.out.println("PASS: Customer details entered");

            checkout.clickContinue();
            pause();

            // STEP 6: Overview validation
            if (checkout.getOverviewTitle().equals("Checkout: Overview")) {

                System.out.println("PASS: Checkout overview displayed");

            } else {

                throw new AssertionError("Checkout overview validation failed");
            }

            pause();

            // STEP 7: Finish order
            checkout.clickFinish();
            pause();

            if (checkout.getConfirmationMessage()
                    .equals("Thank you for your order!")) {

                System.out.println("PASS: Order completed successfully");

            } else {

                throw new AssertionError("Order confirmation failed");
            }

            pause();

            // STEP 8: Logout
            MenuPage mp = new MenuPage(driver);

            mp.openMenu();
            pause();

            mp.logout();
            pause();

            // Handle JavaScript alert if present
            handleAlert(driver);

            // Validate logout
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            if (wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("login-button")
                    )).isDisplayed()) {

                System.out.println("PASS: Logout successful");

            } else {

                throw new AssertionError("Logout validation failed");
            }

        } catch (Exception e) {

            System.out.println("TEST FAILED: " + e.getMessage());

            throw new RuntimeException(e);

        } finally {

            pause();
            driver.quit();
        }
    }
}
