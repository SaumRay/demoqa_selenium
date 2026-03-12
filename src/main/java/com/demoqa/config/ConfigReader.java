package com.demoqa.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    static {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_PATH);
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage());
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static String getBrowser()         { return get("browser"); }
    public static String getBaseUrl()         { return get("base.url"); }
    public static boolean isHeadless()        { return getBoolean("headless"); }
    public static int getImplicitWait()       { return getInt("implicit.wait"); }
    public static int getExplicitWait()       { return getInt("explicit.wait"); }
    public static int getPageLoadTimeout()    { return getInt("page.load.timeout"); }
    public static boolean screenshotOnFail()  { return getBoolean("screenshot.on.failure"); }
    public static String getScreenshotPath()  { return get("screenshot.path"); }
    public static String getReportPath()      { return get("report.path"); }
}
