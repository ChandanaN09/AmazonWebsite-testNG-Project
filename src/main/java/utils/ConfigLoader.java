package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private static Properties properties;

    static {
        try {
            // Load config.properties file
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("⚠️ Failed to load config.properties file!");
        }
    }

    // Method to fetch values
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}

