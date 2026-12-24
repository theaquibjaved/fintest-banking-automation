package com.aquib.fintest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AccountsOverviewPage extends BasePage{

    private final By pageHeading = By.xpath("//*[@id='showOverview']/h1");
    private final By accountTable = By.id("accountTable");
    private final By accountRows = By.cssSelector("#accountTable tbody tr");

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountOverviewDisplayed(){
        return isDisplayed(pageHeading);
    }

    public String getPageHeading(){
        return getText(pageHeading);
    }

    //-------ACCOUNT OVERVIEW TABLE-----------------------

    public int getAccountCount() {
        List<WebElement> rows = driver.findElements(accountRows);
        return rows.size();
    }

    public String getAccountNumber(int row) {
        List<WebElement> rows = driver.findElements(accountRows);
        return rows.get(row)
                .findElement(By.xpath("./td[1]/a"))
                .getText();
    }

    public String getAccountBalance(int row) {
        List<WebElement> rows = driver.findElements(accountRows);
        return rows.get(row)
                .findElement(By.xpath("./td[2]"))
                .getText();
    }

    public String getAvailableAmount(int row) {
        List<WebElement> rows = driver.findElements(accountRows);
        return rows.get(row)
                .findElement(By.xpath("./td[3]"))
                .getText();
    }

    public boolean hasAccountDetails() {
        if (getAccountCount() == 0) {
            return false;
        }
        return !getAccountNumber(0).isBlank()
                && !getAccountBalance(0).isBlank()
                && !getAvailableAmount(0).isBlank();
    }

    public String getAccountBalanceByNumber(String accountNumber) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .ignoring(StaleElementReferenceException.class)
                .withMessage("Account not found: " + accountNumber)
                .until(d -> {
                    List<WebElement> rows = d.findElements(By.xpath("//table[@id='accountTable']//tbody/tr"));

                    for (WebElement row : rows) {
                        List<WebElement> cells = row.findElements(By.tagName("td"));

                        if (cells.size() > 1 && cells.get(0).getText().trim().equals(accountNumber)) {
                            String balance = cells.get(1).getText().trim();
                            return balance.isEmpty() ? null : balance;
                        }
                    }
                    return null; // to try again
                });
    }

    public void openAccount(String accountNumber) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(accountNumber))).click();
        wait.until(ExpectedConditions.urlContains("activity.htm?id=" + accountNumber));
    }
}
