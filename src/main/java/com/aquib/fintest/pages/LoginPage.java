
package com.aquib.fintest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("input[value='Log In']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {

        sendKeys(usernameField, username);
        sendKeys(passwordField, password);
        click(loginButton);
    }
}
