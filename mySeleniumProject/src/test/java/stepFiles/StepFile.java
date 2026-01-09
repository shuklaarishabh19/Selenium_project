package stepFiles;

import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageFiles.PageFile;
import utils.TestContext;

import java.io.FileNotFoundException;

public class StepFile {

    private final TestContext testContext;
    private final PageFile pageFile;

    public StepFile(TestContext testContext) {
        this.testContext = testContext;
        this.pageFile = new PageFile(testContext); // Inject TestContext
    }

    @Given("user open {string}")
    public void userOpen(String url) {
        pageFile.openUrl(url);
    }

    @And("fills username {string} with password {string}")
    public void fillsUsernameWithPassword(String username, String password) {
        pageFile.fillUsernameWithPassword(username, password);
    }

    @And("clicks on login button")
    public void clicksOnLoginButton() {
        pageFile.clickOnLoginButton();
    }

    @Then("login should be done successfully")
    public void loginShouldBeDoneSuccessfully() {
        assertTrue(pageFile.isLoginSuccessful());
    }

    @Given("user opens an url from config")
    public void userOpensAnUrlFromConfig() {
        pageFile.openUrlGivenInConfig();
    }


}