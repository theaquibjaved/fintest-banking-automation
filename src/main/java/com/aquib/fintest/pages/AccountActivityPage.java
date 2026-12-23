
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
}
