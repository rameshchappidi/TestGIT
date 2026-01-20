package com.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigLoader {
    private static final String CONFIG_FILE = "/config.properties";
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigLoader.class.getResourceAsStream(CONFIG_FILE)) {
            if (input != null) {
                PROPERTIES.load(input);
            }
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Failed to load " + CONFIG_FILE + ": " + e.getMessage());
        }
    }

    private ConfigLoader() {
    }

    public static String getBaseUrl() {
        return getOrDefault("baseUrl", "https://the-internet.herokuapp.com");
    }

    public static String getBrowser() {
        return getOrDefault("browser", "chrome");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getOrDefault("headless", "false"));
    }

    public static long getTimeoutSeconds() {
        return Long.parseLong(getOrDefault("timeoutSeconds", "10"));
    }

    private static String getOrDefault(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }
        return PROPERTIES.getProperty(key, defaultValue);
    }
}
