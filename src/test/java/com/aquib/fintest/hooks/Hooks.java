package com.aquib.fintest.hooks;

import com.aquib.fintest.context.TestContext;
import com.aquib.fintest.driver.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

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

    @AfterStep
    public void afterStep(Scenario scenario) {
        byte[] screenshot = ((TakesScreenshot)testContext.getDriver()).getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", "Step");
    }

    @After
    public void tearDown(Scenario scenario) {
        try{
            if(scenario.isFailed()){
                byte[] screenshot = ((TakesScreenshot)testContext.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }
        }finally {
            DriverFactory.quitDriver();
        }
    }
}