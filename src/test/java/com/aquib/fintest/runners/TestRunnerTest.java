
package com.aquib.fintest.runners;

import com.aquib.fintest.reporting.ApiTestListener;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;

@Listeners(ApiTestListener.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.aquib.fintest.stepdefinitions",
                "com.aquib.fintest.hooks"
        },
        tags = "not @ignore",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "com.aquib.fintest.reporting.CucumberExtentPlugin",
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true
)
public class TestRunnerTest extends AbstractTestNGCucumberTests {
        @DataProvider(parallel = false)
        @Override
        public Object[][] scenarios() {
                return super.scenarios();
        }
}