package commonCode;

import java.time.Duration;

import core.DriverManager;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.TestContext;

public class Common {

    private final TestContext testContext;
    Actions actions;

    public Common(TestContext testContext) {
        this.testContext = testContext;
        this.actions = new Actions(testContext.getDriver());
    }


    public void openTheUrl(String url) {
        testContext.getDriver().get(url);
    }

    public void waitElement(By element) {
        testContext.getWait().until(ExpectedConditions.visibilityOfElementLocated(element));
    }

    public void writeText(By element, String text) {
        waitElement(element);
        testContext.getDriver().findElement(element).sendKeys(text);
    }

    public void click(By element) {
        waitElement(element);
        testContext.getDriver().findElement(element).click();
    }

    public boolean isDisplayed(By element) {
        waitElement(element);
        return testContext.getDriver().findElement(element).isDisplayed();
    }

    public void scrollToElement(By element) {
        actions.scrollToElement(testContext.getDriver().findElement(element));
    }

}