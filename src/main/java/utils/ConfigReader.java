package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    public static void loadConfig() {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties file not found in src/test/resources. " +
                                           "Please make sure it exists and is properly placed.");
            }
            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties. Check file syntax and encoding.", e);
        }
    }

    public static String get(String key) {
        String sysPropValue = System.getProperty(key);
        if (sysPropValue != null && !sysPropValue.trim().isEmpty()) {
            return sysPropValue;
        }

        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Key '" + key + "' not found or is empty in config.properties or system properties.");
        }
        return value.trim();
    }
}
