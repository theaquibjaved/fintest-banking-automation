package com.aquib.fintest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransferFundsPage extends BasePage {

    private final By transferFundsLink = By.linkText("Transfer Funds");

    private final By amountField = By.id("amount");
    private final By fromAccount = By.id("fromAccountId");
    private final By toAccount = By.id("toAccountId");
    private final By fromAccountDropdown = By.id("fromAccountId");
    private final By toAccountDropdown = By.id("toAccountId");


    private final By transferButton = By.cssSelector("input[value='Transfer']");

    private final By confirmationHeading = By.cssSelector("#showResult h1");

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    public void openTransferFunds() {
        click(transferFundsLink);
    }

    public void enterAmount(String amount) {
        sendKeys(amountField, amount);
    }

    public void selectFromAccount(int index) {
        new Select(waitForVisibility(fromAccount))
                .selectByIndex(index);
    }

    public void selectToAccount(int index) {
        new Select(waitForVisibility(toAccount))
                .selectByIndex(index);
    }

    public void submitTransfer() {
        click(transferButton);
    }

    public String getConfirmationMessage() {
        return getText(confirmationHeading);
    }

    public String getSelectedFromAccount() {
        return new Select(waitForVisibility(fromAccountDropdown))
                .getFirstSelectedOption()
                .getText();
    }

    public String getSelectedToAccount() {
        return new Select(waitForVisibility(toAccountDropdown))
                .getFirstSelectedOption()
                .getText();
    }

    private void selectAccount(By dropdown, String accountNumber) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .ignoring(NoSuchElementException.class, StaleElementReferenceException.class)
                .until(d -> {
                    new Select(d.findElement(dropdown)).selectByVisibleText(accountNumber);
                    return true;
                });
    }

    public void selectFromAccountByNumber(String accountNumber) {
        selectAccount(By.id("fromAccountId"), accountNumber);
    }

    public void selectToAccountByNumber(String accountNumber) {
        new Select(waitForVisibility(toAccountDropdown))
                .selectByVisibleText(accountNumber);
    }


    public String getAccountNumberOtherThan(String excluded) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .withMessage("No second account found. Open another account for this user.")
                .until(d -> new Select(d.findElement(By.id("toAccountId")))
                        .getOptions().stream()
                        .map(option -> option.getText().trim())
                        .filter(number -> !number.isEmpty() && !number.equals(excluded))
                        .findFirst()
                        .orElse(null));
    }
}