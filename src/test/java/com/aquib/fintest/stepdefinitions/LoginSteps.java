package com.aquib.fintest.stepdefinitions;

import com.aquib.fintest.config.ConfigReader;
import com.aquib.fintest.context.TestContext;
import com.aquib.fintest.pages.AccountActivityPage;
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
    private AccountActivityPage accountActivityPage;

    private final TestContext testContext;

    private final ConfigReader config = new ConfigReader();

    public LoginSteps(TestContext testContext) {
        this.testContext = testContext;
    }

    // --------------LOGIN------------------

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

    //-------------------ACCOUNTS OVERVIEW------------------------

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
                "Account Overview page was not displayed");
        System.out.println("Page heading: " + accountsOverviewPage.getPageHeading());
    }

    @Then("account details should be displayed")
    public void accountDetailsShouldBeDisplayed() {
        Assert.assertTrue(
                accountsOverviewPage.hasAccountDetails(),
                "Account details were not displayed");
    }

    @Then("account balance should be {string}")
    public void accountBalanceShouldBe(String expectedBalance) {
        String actualBalance = accountsOverviewPage.getAccountBalanceByNumber("13566");
        Assert.assertEquals(actualBalance, expectedBalance,
                "Account balance does not match");
    }

    //-------------------ACCOUNT DETAILS---------------------------

    @When("user opens account {string}")
    public void userOpensAccount(String accountNumber) {
        accountsOverviewPage = new AccountsOverviewPage(driver);
        accountsOverviewPage.openAccount(accountNumber);
        accountActivityPage = new AccountActivityPage(driver);
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page title: " + driver.getTitle());
    }

    @Then("account details page should be displayed")
    public void accountActivityPageShouldBeDisplayed() {
        Assert.assertTrue(
                accountActivityPage.isAccountDetailsDisplayed(),
                "Account Details page was not displayed");

        Assert.assertEquals(
                accountActivityPage.getPageHeading(),
                "Account Details");
    }

    @Then("account details should show account number {string}")
    public void accountDetailsShouldShowAccountNumber(String expectedAccountNumber) {
        Assert.assertEquals(
                accountActivityPage.getAccountNumber(),
                expectedAccountNumber
        );
    }

    //--------------TRANSACTION HISTORY---------------

    @Then("transaction history should be displayed")
    public void transactionHistoryShouldBeDisplayed() {
        Assert.assertTrue(
                accountActivityPage.isTransactionHistoryDisplayed(),
                "Transaction history was not displayed");
    }

    @Then("transaction history should contain at least one transaction")
    public void transactionHistoryShouldContainAtLeastOneTransaction() {
        Assert.assertTrue(
                accountActivityPage.getTransactionCount() > 0,
                "No transactions were found");
    }
}