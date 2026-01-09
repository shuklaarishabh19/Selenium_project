package hooks;

import core.DriverManager;
import io.cucumber.java.*;
import io.cucumber.java.Scenario;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtil;
import utils.TestContext;

import java.io.IOException;

@Slf4j
public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }


    @Before
    public void beforeScenario(Scenario scenario) {
        boolean isApiTest = scenario.getSourceTagNames().contains("@API");
        if (!isApiTest) {
            testContext.initializeDriver();
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (!scenario.getSourceTagNames().contains("@API")) {
            if (scenario.isFailed() && testContext.getDriver() != null) {
                TakesScreenshot takesScreenshot = (TakesScreenshot) testContext.getDriver();
                byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        }
        testContext.clearContext();
    }
}
