package com.toolshop.core;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TestDataManager {

    private static final Map<String, JsonObject> CACHE = new ConcurrentHashMap<>();

    private TestDataManager() {
    }

    private static JsonObject loadTestData(String fileName) {

        String path = "testdata/" + fileName + ".json";

        InputStream input = TestDataManager.class.getClassLoader().getResourceAsStream(path);

        if (input == null) {
            throw new IllegalStateException("Test data file not found: " + path);
        }

        try (InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {

            return JsonParser.parseReader(reader).getAsJsonObject();

        } catch (IOException e) {
            throw new IllegalStateException("Cannot read test data file: " + path, e);
        }
    }

    public static String getData(
            String fileName, String dataKey, String field) {

        JsonObject data = CACHE.computeIfAbsent(fileName, TestDataManager::loadTestData);

        if (!data.has(dataKey)) {
            throw new IllegalArgumentException("Test data not found: " + fileName + "." + dataKey);
        }

        JsonObject testData = data.getAsJsonObject(dataKey);

        if (testData.has(field + "Env")) {
            String envKey = testData.get(field + "Env").getAsString();
            return ConfigManager.get(envKey);
        }

        if (!testData.has(field)) {
            throw new IllegalArgumentException("Field not found: " + dataKey + "." + field);
        }

        return testData.get(field).getAsString();
    }

    public static String getUserData(String userType, String field) {
        return getData("users", userType, field);
    }
}