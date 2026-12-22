package com.aquib.fintest;

import com.aquib.fintest.config.ConfigReader;
import com.aquib.fintest.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    @Test
    public void launchBrowser() {

        ConfigReader config = new ConfigReader();

        DriverFactory.initDriver();

        WebDriver driver = DriverFactory.getDriver();

        driver.get(config.getProperty("base.url"));

        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());

        DriverFactory.quitDriver();
    }
}