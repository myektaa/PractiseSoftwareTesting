package com.toolshop.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Locale;
import java.util.HashMap;
import java.util.Map;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver() {

        String browser = ConfigManager.getBrowser().trim().toLowerCase(Locale.ROOT);

        boolean headless = ConfigManager.isHeadless();

        return switch (browser) {
            case "chrome" -> createChromeDriver(headless);
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    private static WebDriver createChromeDriver(boolean headless) {

        ChromeOptions options = new ChromeOptions();

        String language = ConfigManager.get("browser_language");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("intl.accept_languages", language);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--lang=" + language);

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        } else {
            options.addArguments("--start-maximized");
        }
        return new ChromeDriver(options);
    }
}