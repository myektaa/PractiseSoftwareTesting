package com.toolshop.hooks;

import com.thoughtworks.gauge.BeforeScenario;
import com.thoughtworks.gauge.AfterScenario;
import com.toolshop.core.DriverManager;

public class UiHooks {

    @BeforeScenario(tags = {"ui"})
    public void setUp() {
        DriverManager.initializeDriver();
    }

    @AfterScenario(tags = {"ui"})
    public void tearDown() {
        DriverManager.quitDriver();
    }
}