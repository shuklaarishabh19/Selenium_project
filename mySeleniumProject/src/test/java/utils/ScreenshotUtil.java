package utils;

import core.DriverManager;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    private static String SCREENSHOT_PATH = "screenshots/";

    public static void takeScreenshot(WebDriver driver, String scenarioName) throws IOException {

        String screenshotName = "img_" + scenarioName + ".png";
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
        File destination = new File(SCREENSHOT_PATH + screenshotName);

        FileUtils.copyFile(srcFile, destination);
    }
}
