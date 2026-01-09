package utils;

import core.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class TestContext {

    // Thread-safe context data map (isolated per scenario thread)
    private static final ThreadLocal<Map<String, Object>> scenarioContext = ThreadLocal.withInitial(HashMap::new);


    public void initializeDriver() {
        DriverManager.getDriver();
    }

    public WebDriver getDriver() {
        return DriverManager.getDriver();
    }

    public void quitDriver() {
        DriverManager.quitDriver();
    }

    public WebDriverWait getWait() {
        long explicitWait = Long.parseLong((String) ConfigReader.resourceConfig.get("explicit.wait"));
        return new WebDriverWait(getDriver(), Duration.ofSeconds(explicitWait));
    }

    // Store data in scenario context (isolated per scenario)
    public void setDataInContext(String key, Object value) {
        scenarioContext.get().put(key, value);
    }

    // Retrieve data from scenario context
    @SuppressWarnings("unchecked")
    public <T> T getDataFromContext(String key) {
        return (T) scenarioContext.get().get(key);
    }

    // Remove a key from context
    public void removeDataFromContext(String key) {
        scenarioContext.get().remove(key);
    }

    // Clear entire scenario context (called at end of scenario)
    public void clearContext() {
        scenarioContext.get().clear();
        scenarioContext.remove(); // Prevent memory leaks
    }
}
