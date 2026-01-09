package runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "@target/failed_scenarios.txt",  // Run failed scenarios
        glue = "stepFiles",
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-reports-retry.html",  // Separate HTML report for retries
                "json:target/cucumber-reports-retry.json"
        }
)
public class FailureReRunner extends AbstractTestNGCucumberTests {
        @Override
        @DataProvider(parallel = false) // Enables parallel execution of scenarios
        public Object[][] scenarios() {
                return super.scenarios();
        }
}

