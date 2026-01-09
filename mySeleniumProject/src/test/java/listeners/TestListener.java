package listeners;

import core.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.IAnnotationTransformer;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;
import utils.ScreenshotUtil;
import utils.TestContext;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;


public class TestListener implements ITestListener {

    private final TestContext testContext;

    public TestListener(TestContext testContext) {
        this.testContext = testContext;
    }


    @Override
    public void onTestFailure(ITestResult result) {
        try {
            ScreenshotUtil.takeScreenshot(testContext.getDriver(), result.getInstanceName() + System.currentTimeMillis());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
