package practice.pA;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinks {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    private void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testBrokenLinks() {
        driver.get("https://brokenlinkcheck.com/sample-page.html");
        List<WebElement> allLinks = driver.findElements(By.xpath("//a"));

        for (WebElement currentLink : allLinks) {
            String currentUrl = currentLink.getDomAttribute("href");
            if (currentUrl == null || currentUrl.isEmpty()) {
                System.out.println("Empty href..skipping");
                continue;
            }

            try {
                HttpURLConnection connection = (HttpURLConnection) new URL(currentUrl).openConnection();
                connection.setRequestMethod("HEAD");
                connection.connect();
                int responseCode = connection.getResponseCode();

                if (responseCode >= 200 && responseCode < 300) {
                    System.out.println(currentUrl + " is Perfect");
                } else {
                    System.out.println(currentUrl + " is Broken");
                }
            } catch (Exception e) {
                System.out.println(currentUrl + " is Broken");
                System.out.println(e);
            }

        }
    }


    @AfterClass
    private void tearDown() {
        if (driver != null) driver.quit();
    }
}
