package com.aquib.fintest.stepdefinitions;

import com.aquib.fintest.config.ConfigReader;
import com.aquib.fintest.context.TestContext;
import com.aquib.fintest.pages.*;

import com.aquib.fintest.testdata.UserData;
import com.aquib.fintest.utils.ExcelReader;
import com.aquib.fintest.utils.JsonReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;

public class StepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private AccountsOverviewPage accountsOverviewPage;
    private AccountActivityPage accountActivityPage;
    private TransferFundsPage transferFundsPage;
    private UserData userData;

    private double fromBalanceBefore;
    private double toBalanceBefore;
    private String fromAccountNumber;
    private String toAccountNumber;

    private final TestContext testContext;

    private final ConfigReader config = new ConfigReader();

    public StepDefinitions(TestContext testContext) {
        this.testContext = testContext;
    }

    // --------------LOGIN------------------

    @Given("user is on the ParaBank login page")
    public void userIsOnLoginPage() {
        driver = testContext.getDriver();

        driver.get(config.getApplicationUrl());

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
        dashboardPage = new DashboardPage(testContext.getDriver());
        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard was not displayed after login"
        );
    }

    @Given("user is logged in")
    public void userIsLoggedIn() {

        driver = testContext.getDriver();

        driver.get(config.getApplicationUrl());

        loginPage = new LoginPage(driver);

        loginPage.login(
                config.getProperty("username"),
                config.getProperty("password")
        );

        userData = JsonReader.getUserByUsername(
                config.getProperty("username")
        );

        testContext.setData("userData", userData);
    }

    @When("user logs in using JSON data for {string}")
    public void userLogsInUsingJsonData(String username) {
        userData = JsonReader.getUserByUsername(username);
        testContext.setData("userData", userData);

        LoginPage loginPage = new LoginPage(testContext.getDriver());
        loginPage.login(
                userData.getUsername(),
                config.getProperty("password")
        );
    }

    @When("user logs in using Excel data for {string}")
    public void userLogsInUsingExcelData(String username) {

        userData = ExcelReader.getUserByUsername(
                "users.xlsx",
                "users",
                username
        );

        LoginPage loginPage = new LoginPage(testContext.getDriver());
        loginPage.login(
                userData.getUsername(),
                userData.getPassword()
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

    @Then("account balance should match configured test data")
    public void accountBalanceShouldMatchConfiguredTestData() {
        String accountNumber = userData.getAccountNumber();
        double uiBalance = getBalanceAsDouble(accountNumber);

        double apiBalance = given()
                .accept(ContentType.JSON)
                .when()
                .get(ConfigReader.getBaseUrl() + "/services/bank/accounts/" + accountNumber)
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getDouble("balance");

        System.out.println("Account number: " + accountNumber);
        System.out.println("UI balance: " + uiBalance);
        System.out.println("API balance: " + apiBalance);

        Assert.assertEquals(uiBalance, apiBalance, 0.01,
                "UI balance does not match API balance");
    }

    @When("user opens account overview after transfer")
    public void userOpensAccountOverviewAfterTransfer() {
        dashboardPage = new DashboardPage(driver);
        dashboardPage.openAccountOverview();
        accountsOverviewPage = new AccountsOverviewPage(driver);
    }


    //-------------------ACCOUNT DETAILS---------------------------

    @When("user opens the configured account")
    public void userOpensConfiguredAccount() {
        accountsOverviewPage = new AccountsOverviewPage(driver);

        accountsOverviewPage.openAccount(userData.getAccountNumber());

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

    @Then("account details should match configured test data")
    public void accountDetailsShouldMatchConfiguredTestData() {
        Assert.assertEquals(
                accountActivityPage.getAccountNumber(),
                userData.getAccountNumber(),
                "Account number does not match configured test data"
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

    //-----------------TRANSFER FUNDS--------------------

    @When("user opens the transfer funds page")
    public void userOpensTransferFundsPage() {
        transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.openTransferFunds();
    }

    @When("user transfers the configured amount between accounts")
    public void userTransfersConfiguredAmountBetweenAccounts() {

        String amount = userData.getTransferAmount();

        Assert.assertNotNull(
                amount,
                "Transfer amount is missing from test data"
        );

        // Capture selected account numbers
        fromAccountNumber = transferFundsPage.getSelectedFromAccount();
        toAccountNumber = transferFundsPage.getAccountNumberOtherThan(fromAccountNumber);

        // Navigate to Account Overview to capture original balances
        dashboardPage = new DashboardPage(driver);
        dashboardPage.openAccountOverview();

        accountsOverviewPage = new AccountsOverviewPage(driver);

        fromBalanceBefore = getBalanceAsDouble(fromAccountNumber);
        toBalanceBefore = getBalanceAsDouble(toAccountNumber);

        // Return to Transfer Funds page
        transferFundsPage = new TransferFundsPage(driver);
        transferFundsPage.openTransferFunds();

        // Select the same accounts
        transferFundsPage.selectFromAccountByNumber(fromAccountNumber);
        transferFundsPage.selectToAccountByNumber(toAccountNumber);

        transferFundsPage.enterAmount(amount);
        transferFundsPage.submitTransfer();
    }

    private double getBalanceAsDouble(String accountNumber) {

        String balance = accountsOverviewPage
                .getAccountBalanceByNumber(accountNumber);

        return Double.parseDouble(
                balance.replace("$", "").replace(",", "").trim()
        );
    }

    @Then("transfer should be completed successfully")
    public void transferShouldBeCompletedSuccessfully() {
        Assert.assertEquals(
                transferFundsPage.getConfirmationMessage(),
                "Transfer Complete!");
    }

    @Then("account balances should reflect the configured transfer")
    public void accountBalancesShouldReflectConfiguredTransfer() {
        double transferAmount = Double.parseDouble(userData.getTransferAmount());

        dashboardPage = new DashboardPage(driver);
        dashboardPage.openAccountOverview();

        accountsOverviewPage = new AccountsOverviewPage(driver);

        double fromBalanceAfter = getBalanceAsDouble(fromAccountNumber);
        double toBalanceAfter = getBalanceAsDouble(toAccountNumber);

        Assert.assertEquals(
                fromBalanceAfter,
                fromBalanceBefore - transferAmount,
                0.01,
                "Source account balance was not updated correctly"
        );

        Assert.assertEquals(
                toBalanceAfter,
                toBalanceBefore + transferAmount,
                0.01,
                "Destination account balance was not updated correctly"
        );
    }
}