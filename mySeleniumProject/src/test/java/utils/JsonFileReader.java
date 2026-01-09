package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class JsonFileReader {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Generic method to convert a JSON file to a Java object
     *
     * @param filePath Path to the JSON file
     * @param classOfT Class type of the Java object
     * @param <T>      Type parameter
     * @return Java object of type T
     */
    public static <T> T fromJsonFile(String filePath, Class<T> classOfT) {
        try {
            return gson.fromJson(new FileReader(filePath), classOfT);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("JSON file not found at: " + filePath, e);
        }
    }
}
