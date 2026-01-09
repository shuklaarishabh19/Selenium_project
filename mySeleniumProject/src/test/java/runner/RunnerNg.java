package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import listeners.AnnotationTransformer;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(listeners.AnnotationTransformer.class)
@CucumberOptions(
        plugin = {
                "pretty",  // Improved console output
                "html:target/cucumber-reports.html",  // Generate an HTML report
                "rerun:target/failed_scenarios.txt",  // Store failed test cases for re-execution
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        features = "src/test/resources/features", // Path to the feature files
        glue = {"stepFiles", "hooks", "utils"},           // Package with step definitions
        tags = "@qwerty",
        monochrome = true
)
public class RunnerNg extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = false) // Enables parallel execution of scenarios
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @BeforeClass
    public void setThreadCount(ITestContext context) {
        context.getCurrentXmlTest().getSuite().setDataProviderThreadCount(2);
    }
}
