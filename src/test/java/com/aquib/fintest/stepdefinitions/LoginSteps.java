package com.aquib.fintest.stepdefinitions;

import com.aquib.fintest.config.ConfigReader;
import com.aquib.fintest.driver.DriverFactory;
import com.aquib.fintest.pages.DashboardPage;
import com.aquib.fintest.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    private final ConfigReader config = new ConfigReader();

    @Given("user is on the ParaBank login page")
    public void userIsOnLoginPage() {
        driver = DriverFactory.getDriver();

        driver.get(config.getProperty("base.url"));

        loginPage = new LoginPage(driver);
    }

    @When("user logs in with valid credentials")
    public void userLogsInWithValidCredentials() {
        loginPage.login(
                config.getProperty("username"),
                config.getProperty("password")
        );

        dashboardPage = new DashboardPage(driver);
    }

    @Then("user should be redirected to the dashboard")
    public void userShouldBeRedirectedToDashboard() {
        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard was not displayed after login"
        );
    }
}