
package com.aquib.fintest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountActivityPage extends BasePage {

    private final By pageHeading = By.xpath("//*[@id='accountDetails']/h1");

    private final By accountNumber = By.id("accountId");
    private final By accountType = By.id("accountType");
    private final By balance = By.id("balance");
    private final By availableBalance = By.id("availableBalance");

    public AccountActivityPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountDetailsDisplayed() {
        return isDisplayed(pageHeading);
    }

    public String getPageHeading() {
        return getText(pageHeading);
    }

    public String getAccountNumber() {
        return getText(accountNumber);
    }

    public String getAccountType() {
        return getText(accountType);
    }

    public String getBalance() {
        return getText(balance);
    }

    public String getAvailableBalance() {
        return getText(availableBalance);
    }

    //--------------TRANSACTION HISTORY-------------

    private final By transactionTable = By.id("transactionTable");

    private final By transactionRows =
            By.cssSelector("#transactionTable tbody tr");

    public boolean isTransactionHistoryDisplayed() {
        return isDisplayed(transactionTable);
    }

    public int getTransactionCount() {
        return driver.findElements(transactionRows).size();
    }

    public String getTransactionDate(int row) {
        return driver.findElements(transactionRows)
                .get(row)
                .findElement(By.xpath("./td[1]"))
                .getText();
    }

    public String getTransactionDescription(int row) {
        return driver.findElements(transactionRows)
                .get(row)
                .findElement(By.xpath("./td[2]"))
                .getText();
    }

    public String getTransactionDebit(int row) {
        return driver.findElements(transactionRows)
                .get(row)
                .findElement(By.xpath("./td[3]"))
                .getText();
    }

    public String getTransactionCredit(int row) {
        return driver.findElements(transactionRows)
                .get(row)
                .findElement(By.xpath("./td[4]"))
                .getText();
    }
}
