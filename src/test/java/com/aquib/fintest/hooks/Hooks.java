package com.aquib.fintest.hooks;

import com.aquib.fintest.context.TestContext;
import com.aquib.fintest.driver.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp() {
        DriverFactory.initDriver();

        testContext.setDriver(DriverFactory.getDriver());
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}