package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class to read properties from config.properties file.
 * Implements Singleton pattern to load properties only once.
 */
public class ConfigReader {
    private static Properties properties;

    /**
     * Initializes and loads the properties file.
     *
     * @return the loaded Properties object
     */
    public static Properties initProperties() {
        if (properties == null) {
            properties = new Properties();
            try {
                FileInputStream ip = new FileInputStream("./src/main/resources/config.properties");
                properties.load(ip);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return properties;
    }

    /**
     * Retrieves a property value by key.
     *
     * @param key the property key
     * @return the property value
     */
    public static String getProperty(String key) {
        if (properties == null) {
            initProperties();
        }
        return properties.getProperty(key);
    }
}
