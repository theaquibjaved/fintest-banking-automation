
package com.aquib.fintest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private final By welcomeMessage = By.cssSelector("#rightPanel h1");

    private final By accountOverviewLink = By.linkText("Accounts Overview");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // verify dashboard is displayed
    public boolean isDashboardDisplayed() {
        return isDisplayed(welcomeMessage);
    }

    // get welcome message
    public String getWelcomeMessage() {
        return getText(welcomeMessage);
    }

    // click account overview
    public void openAccountOverview() {
        click(accountOverviewLink);
    }
}
