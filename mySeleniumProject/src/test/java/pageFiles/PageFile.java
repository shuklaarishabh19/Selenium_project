package pageFiles;

import org.openqa.selenium.By;
import commonCode.Common;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.TestContext;


public class PageFile extends Common {

    private static final Logger log = LoggerFactory.getLogger(PageFile.class);
    private final TestContext testContext;

    public PageFile(TestContext testContext) {
        super(testContext);
        this.testContext = testContext;
    }

    public void openUrl(String url) {
        log.info("--> opening url: {}",url);
        openTheUrl(url);
    }

    public void fillUsernameWithPassword(String username, String password) {
        scrollToElement(By.cssSelector("#user-name"));
        writeText(By.cssSelector("#user-name"), username);
        writeText(By.cssSelector("#password"), password);
    }

    public void clickOnLoginButton() {
        scrollToElement(By.cssSelector("#login-button"));
        click(By.cssSelector("#login-button"));
    }

    public boolean isLoginSuccessful() {
        return isDisplayed(By.cssSelector("#shopping_cart_container > a"));
    }

    public void openUrlGivenInConfig() {
        String url = ConfigReader.resourceConfig.getProperty("app.url");
        openUrl(url);
    }




}