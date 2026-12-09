package com.toolshop.core;

public class ConfigManager {

    private ConfigManager() {
    }

    public static String get(String key) {
        String value = System.getenv(key);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Configuration not found: " + key);
        }
        return value;
    }

    public static String getBaseUrl() {
        return get("base_url");
    }

    public static String getApiBaseUrl() {
        return get("api_base_url");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(get("explicit_wait"));
    }

}
