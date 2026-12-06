
package srinu;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Srinivas {

    @Test
    public void raju() throws InterruptedException {

        // Setup Chrome browser
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open Maya portal
        driver.get("https://maya.adityauniversity.in/");

        Thread.sleep(5000);

        driver.quit();
    }

    @Test
    public void veerara() throws InterruptedException {

        // Setup Edge browser
        WebDriverManager.edgedriver().setup();

        WebDriver eswar = new EdgeDriver();

        eswar.manage().window().maximize();

        // Open Claude website
        eswar.get("https://claude.ai/new");

        Thread.sleep(5000);

        eswar.quit();
    }
}
