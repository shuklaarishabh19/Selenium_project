package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    public static final Properties resourceConfig;

    static {
        resourceConfig = new Properties();
        loadProperties(resourceConfig, "src/test/resources/configFiles/resourceConfig.properties");
    }

    private static void loadProperties(Properties properties, String pathToFile) {
        try (FileInputStream file = new FileInputStream(pathToFile)) {
            properties.load(file);
        } catch (IOException e) {
            System.err.println("WARNING: Could not load properties file: " + pathToFile + " - " + e.getMessage());
        }
    }

}
