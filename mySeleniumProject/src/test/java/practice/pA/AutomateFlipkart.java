package practice.pA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AutomateFlipkart {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;


    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);

        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void testFlipkart() {

        driver.findElement(By.cssSelector("input[class=\"Pke_EE\"]")).sendKeys("Mobile");
        driver.findElement(By.cssSelector("button[type=\"submit\"]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[target=\"_blank\"]>div:last-of-type>div:first-of-type>div[class=\"KzDlHZ\"]")));


        List<WebElement> allHeadings = driver.findElements(By.cssSelector("a[target=\"_blank\"]>div:last-of-type>div:first-of-type>div[class=\"KzDlHZ\"]"));

        for (WebElement element : allHeadings) {
            System.out.println(element.getText());
        }
    }

    @Test
    public void testFlipkart2() {
        actions.moveToElement(driver.findElement(By.xpath("//a[@title='Login']//span"))).perform();

        driver.findElement(By.xpath("//ul//a[@title='My Profile']")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//button[text()='Request OTP']")).isDisplayed());

    }

}
