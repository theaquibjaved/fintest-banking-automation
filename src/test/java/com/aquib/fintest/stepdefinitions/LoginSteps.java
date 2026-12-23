package com.aquib.fintest.stepdefinitions;

import com.aquib.fintest.config.ConfigReader;
import com.aquib.fintest.context.TestContext;
import com.aquib.fintest.driver.DriverFactory;
import com.aquib.fintest.pages.AccountsOverviewPage;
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
    private AccountsOverviewPage accountsOverviewPage;

    private final TestContext testContext;

    private final ConfigReader config = new ConfigReader();

    public LoginSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    @Given("user is on the ParaBank login page")
    public void userIsOnLoginPage() {
        driver = testContext.getDriver();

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

    @Given("user is logged in")
    public void userIsLoggedIn() {

        driver = testContext.getDriver();

        driver.get(config.getProperty("base.url"));

        loginPage = new LoginPage(driver);

        loginPage.login(
                config.getProperty("username"),
                config.getProperty("password")
        );
    }

    @When("user opens account overview")
    public void userOpensAccountOverview() {

        dashboardPage = new DashboardPage(driver);

        dashboardPage.openAccountOverview();

        accountsOverviewPage = new AccountsOverviewPage(driver);
    }

    @Then("account overview page should be displayed")
    public void accountOverviewPageShouldBeDisplayed() {

        Assert.assertTrue(
                accountsOverviewPage.isAccountOverviewDisplayed(),
                "Account Overview page was not displayed"
        );

        System.out.println(
                "Page heading: " + accountsOverviewPage.getPageHeading()
        );
    }
}