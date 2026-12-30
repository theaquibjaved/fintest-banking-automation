package com.aquib.fintest.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.aquib.fintest.stepdefinitions",
                "com.aquib.fintest.hooks"
        },
        tags = "@smoke",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true
)
public class TestRunnerTest extends AbstractTestNGCucumberTests {
}