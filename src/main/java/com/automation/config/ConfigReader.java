package com.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        String path = System.getProperty("config.file", "src/test/resources/config.properties");
        try (FileInputStream input = new FileInputStream(path)) {
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Unable to load config file: " + path + ". " + e.getMessage());
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing configuration property: " + key);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
