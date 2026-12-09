package com.toolshop.core;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.openqa.selenium.By;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class LocatorManager {

    private static final Map<String, JsonObject> CACHE = new ConcurrentHashMap<>();

    private LocatorManager() {
    }

    private static JsonObject loadLocators(String page) {

        String path = "locators/" + page + ".json";

        InputStream input = LocatorManager.class.getClassLoader().getResourceAsStream(path);

        if (input == null) {
            throw new IllegalStateException("Locator file not found: " + path);
        }

        try (InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {

            return JsonParser.parseReader(reader).getAsJsonObject();

        } catch (IOException e) {
            throw new IllegalStateException("Cannot read locator file: " + path, e);
        }
    }

    public static By getLocator(String page, String key) {

        JsonObject locators = CACHE.computeIfAbsent(page, LocatorManager::loadLocators);

        if (!locators.has(key)) {
            throw new IllegalArgumentException("Locator not found: " + page + "." + key);
        }

        JsonObject locator = locators.getAsJsonObject(key);

        String type = locator.get("type").getAsString();
        String value = locator.get("value").getAsString();

        return switch (type) {
            case "id" -> By.id(value);
            case "css" -> By.cssSelector(value);
            case "xpath" -> By.xpath(value);
            case "name" -> By.name(value);
            case "className" -> By.className(value);
            case "tagName" -> By.tagName(value);
            case "linkText" -> By.linkText(value);
            case "partialLinkText" -> By.partialLinkText(value);

            default -> throw new IllegalArgumentException("Unsupported locator type: " + type);
        };
    }
}