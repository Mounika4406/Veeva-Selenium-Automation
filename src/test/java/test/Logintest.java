
package test;

import Pages.Loginpage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logintest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        int passed = 0;
        int failed = 0;

        try {
            driver.manage().window().maximize();

            Loginpage lp = new Loginpage(driver);

            String invalidError =
                    "Epic sadface: Username and password do not match any user in this service";

            String usernameError =
                    "Epic sadface: Username is required";

            String passwordError =
                    "Epic sadface: Password is required";

            // TC01: Correct username + correct password
            if (runTest(driver, lp, "TC01",
                    "standard_user", "secret_sauce",
                    true, "")) {
                passed++;
            } else {
                failed++;
            }

            // TC02: Wrong username + correct password
            if (runTest(driver, lp, "TC02",
                    "wrong_user", "secret_sauce",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC03: Correct username + wrong password
            if (runTest(driver, lp, "TC03",
                    "standard_user", "wrong_password",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC04: Wrong username + wrong password
            if (runTest(driver, lp, "TC04",
                    "wrong_user", "wrong_password",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC05: Empty username + correct password
            if (runTest(driver, lp, "TC05",
                    "", "secret_sauce",
                    false, usernameError)) {
                passed++;
            } else {
                failed++;
            }

            // TC06: Correct username + empty password
            if (runTest(driver, lp, "TC06",
                    "standard_user", "",
                    false, passwordError)) {
                passed++;
            } else {
                failed++;
            }

            // TC07: Both fields empty
            if (runTest(driver, lp, "TC07",
                    "", "",
                    false, usernameError)) {
                passed++;
            } else {
                failed++;
            }

            // TC08: Duplicate wrong credentials
            if (runTest(driver, lp, "TC08",
                    "wrong_user", "wrong_password",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC09: Uppercase username
            if (runTest(driver, lp, "TC09",
                    "STANDARD_USER", "secret_sauce",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC10: Uppercase password
            if (runTest(driver, lp, "TC10",
                    "standard_user", "SECRET_SAUCE",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC11: Username with spaces
            if (runTest(driver, lp, "TC11",
                    " standard_user ", "secret_sauce",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC12: Password with spaces
            if (runTest(driver, lp, "TC12",
                    "standard_user", " secret_sauce ",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // TC13: Special characters
            if (runTest(driver, lp, "TC13",
                    "!@#$%^", "!@#$%^",
                    false, invalidError)) {
                passed++;
            } else {
                failed++;
            }

            // Final summary
            System.out.println("\n========== TEST SUMMARY ==========");
            System.out.println("Total Test Cases: 13");
            System.out.println("Passed: " + passed);
            System.out.println("Failed: " + failed);
            System.out.println("==================================");

            Thread.sleep(5000);

        } finally {
            driver.quit();
        }
    }

    // Reusable test method
    public static boolean runTest(
            WebDriver driver,
            Loginpage lp,
            String testCase,
            String username,
            String password,
            boolean expectedSuccess,
            String expectedError) {

        try {
            // Open login page for every test
            driver.get("https://www.saucedemo.com/");

            // Enter username if not empty
            if (!username.isEmpty()) {
                lp.username(username);
            }

            // Enter password if not empty
            if (!password.isEmpty()) {
                lp.password(password);
            }

            // Click login
            lp.login2();

            // Validate successful login
            if (expectedSuccess) {

                if (lp.getCurrentURL().contains("inventory.html")) {
                    System.out.println(testCase + " PASS: Login successful");
                    return true;
                } else {
                    System.out.println(testCase + " FAIL: Login unsuccessful");
                    return false;
                }
            }

            // Validate error message
            String actualError = lp.getErrorMessage();

            if (actualError.equals(expectedError)) {
                System.out.println(testCase + " PASS: Error message correct");
                return true;
            } else {
                System.out.println(testCase + " FAIL: Error message incorrect");
                System.out.println("Expected: " + expectedError);
                System.out.println("Actual: " + actualError);
                return false;
            }

        } catch (Exception e) {
            System.out.println(testCase + " FAIL: " + e.getMessage());
            return false;
        }
    }
}
