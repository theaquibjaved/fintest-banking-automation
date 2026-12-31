package com.aquib.fintest.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config/config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("config.properties not found in config directory");
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    public static String getProperty(String key) {
        String value = System.getProperty(key);

        if (value == null || value.isBlank()) {
            value = properties.getProperty(key);
        }

        if (value == null || value.isBlank()) {
            throw new RuntimeException("Missing configuration property: " + key);
        }

        return value.trim();
    }

    public static String getBaseUrl() {

        String environment = System.getProperty(
                "env",
                properties.getProperty("environment", "local")
        );

        String urlKey = switch (environment.toLowerCase()) {
            case "local" -> "local.base.url";
            case "hosted" -> "hosted.base.url";
            default -> throw new IllegalArgumentException("Unsupported environment: " + environment);
        };

        return getProperty(urlKey);
    }

    public static String getApplicationUrl() {
        return getBaseUrl() + "/index.htm";
    }
}