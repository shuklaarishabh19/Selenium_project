package stepFiles;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageFiles.ApiPageFile;
import pageFiles.PageFile;
import utils.TestContext;

import java.io.FileNotFoundException;
import java.io.IOException;

public class ApiStepFile {
    private final TestContext testContext;
    private final ApiPageFile apiPageFile;

    public ApiStepFile(TestContext testContext) {
        this.testContext = testContext;
        this.apiPageFile = new ApiPageFile(testContext); // Inject TestContext
    }

    @Given("user hits post api request to create user")
    public void userHitsPostApiRequestToCreateUser() throws IOException {
        apiPageFile.hitPostApiToCreateUser();
    }

    @Then("api request should be successfully hits status code as {int}")
    public void apiRequestShouldBeSuccessfullyHitsStatusCodeAsStatusCode(int expectedStatus) {
        Assert.assertEquals(apiPageFile.getApiStatusCode(), expectedStatus);
    }
}
