package com.toolshop.core;

import org.openqa.selenium.WebDriver;

public final class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {
    }

    public static void initializeDriver() {

        if (driver.get() == null) {
            driver.set(DriverFactory.createDriver());
        }
    }

    public static WebDriver getDriver() {

        if (driver.get() == null) {
            throw new IllegalStateException("WebDriver has not been initialized.");
        }

        return driver.get();
    }

    public static void quitDriver() {

        WebDriver currentDriver = driver.get();

        try {
            if (currentDriver != null) {
                currentDriver.quit();
            }
        } finally {
            driver.remove();
        }
    }
}