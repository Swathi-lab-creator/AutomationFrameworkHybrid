package Utilities;

import java.io.InputStream;
import java.util.Properties;

public class utilities {

    private static Properties locProp = new Properties();
    private static Properties configProp = new Properties();

    static {
        try {
            // Load locator file
            InputStream locStream = utilities.class
                    .getClassLoader()
                    .getResourceAsStream("locators/loginPage.loc");
            locProp.load(locStream);

            // Load config file
            InputStream configStream = utilities.class
                    .getClassLoader()
                    .getResourceAsStream("configuration.config");
            configProp.load(configStream);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config/locator files: " + e.getMessage());
        }
    }

    public static String getLocator(String key) {
        return locProp.getProperty(key);
    }

    public static String getConfig(String key) {
        return configProp.getProperty(key);
    }
}