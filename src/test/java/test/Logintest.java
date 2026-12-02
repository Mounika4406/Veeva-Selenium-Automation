package test;

import Pages.Loginpage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logintest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            Loginpage l1 = new Loginpage(driver);

            // TC01: Both credentials correct
            driver.get("https://www.saucedemo.com/");

            l1.username("standard_user");
            l1.password("secret_sauce");
            l1.login2();

            Thread.sleep(2000);

            if (l1.getCurrentURL().contains("inventory.html")) {
                System.out.println("TC01 PASS: Both credentials correct");
            } else {
                System.out.println("TC01 FAIL: Login unsuccessful");
            }

            // TC02: Both credentials incorrect
            driver.get("https://www.saucedemo.com/");

            l1.username("wrong_user");
            l1.password("wrong_password");
            l1.login2();

            Thread.sleep(1000);

            if (l1.getErrorMessage().contains("Username and password do not match")) {
                System.out.println("TC02 PASS: Both credentials incorrect");
            } else {
                System.out.println("TC02 FAIL");
            }

            // TC03: Both fields empty
            driver.get("https://www.saucedemo.com/");

            l1.login2();

            Thread.sleep(1000);

            if (l1.getErrorMessage().contains("Username is required")) {
                System.out.println("TC03 PASS: Both fields empty");
            } else {
                System.out.println("TC03 FAIL");
            }

            // TC04: Correct username, empty password
            driver.get("https://www.saucedemo.com/");

            l1.username("standard_user");
            l1.login2();

            Thread.sleep(1000);

            if (l1.getErrorMessage().contains("Password is required")) {
                System.out.println("TC04 PASS: Password empty");
            } else {
                System.out.println("TC04 FAIL");
            }

            // TC05: Empty username, correct password
            driver.get("https://www.saucedemo.com/");

            l1.password("secret_sauce");
            l1.login2();

            Thread.sleep(1000);

            if (l1.getErrorMessage().contains("Username is required")) {
                System.out.println("TC05 PASS: Username empty");
            } else {
                System.out.println("TC05 FAIL");
            }

            // TC06: Incorrect username, correct password
            driver.get("https://www.saucedemo.com/");

            l1.username("wrong_user");
            l1.password("secret_sauce");
            l1.login2();

            Thread.sleep(1000);

            if (l1.getErrorMessage().contains("Username and password do not match")) {
                System.out.println("TC06 PASS: Incorrect username");
            } else {
                System.out.println("TC06 FAIL");
            }

            // TC07: Correct username, incorrect password
            driver.get("https://www.saucedemo.com/");

            l1.username("standard_user");
            l1.password("wrong_password");
            l1.login2();

            Thread.sleep(1000);

            if (l1.getErrorMessage().contains("Username and password do not match")) {
                System.out.println("TC07 PASS: Incorrect password");
            } else {
                System.out.println("TC07 FAIL");
            }

            Thread.sleep(5000);

        } finally {
            driver.quit();
        }
    }
}