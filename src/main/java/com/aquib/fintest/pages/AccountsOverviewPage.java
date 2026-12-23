package com.aquib.fintest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountsOverviewPage extends BasePage{

    private final By pageHeading = By.xpath("//*[@id='showOverview']/h1");

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountOverviewDisplayed(){
        return isDisplayed(pageHeading);
    }

    public String getPageHeading(){
        return getText(pageHeading);
    }
}
