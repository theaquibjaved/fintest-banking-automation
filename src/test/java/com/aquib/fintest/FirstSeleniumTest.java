
package com.aquib.fintest;

import com.aquib.fintest.config.ConfigReader;
import com.aquib.fintest.driver.DriverFactory;
import com.aquib.fintest.pages.DashboardPage;
import com.aquib.fintest.pages.LoginPage;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    @Test
    public void loginTest() {

        ConfigReader config = new ConfigReader();

        DriverFactory.initDriver();

        try {
            WebDriver driver = DriverFactory.getDriver();

            driver.get(config.getProperty("base.url"));

            LoginPage loginPage = new LoginPage(driver);

            loginPage.login(
                    config.getProperty("username"),
                    config.getProperty("password")
            );

            // Verify dashboard
            DashboardPage dashboardPage = new DashboardPage(driver);

            Assert.assertTrue(
                    dashboardPage.isDashboardDisplayed(),
                    "Dashboard was not displayed after login"
            );

            System.out.println("Welcome message: " + dashboardPage.getWelcomeMessage());

            // Open Account Overview
            dashboardPage.openAccountOverview();

        } finally {
            DriverFactory.quitDriver();
        }
    }
}
