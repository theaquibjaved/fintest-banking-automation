package com.aquib.fintest.driver;


import com.aquib.fintest.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private static final ConfigReader config = new ConfigReader();

    public static void initDriver() {

        String browser = config.getProperty("browser");

        WebDriver webDriver;

        switch (browser.toLowerCase()) {

            case "chrome":
                webDriver = new ChromeDriver();
                break;

            case "edge":
                webDriver = new EdgeDriver();
                break;

            case "firefox":
                webDriver = new FirefoxDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.set(webDriver);

        webDriver.manage().window().maximize();
    }

    public static WebDriver getDriver() {

        WebDriver webDriver = driver.get();

        if (webDriver == null) {
            throw new IllegalStateException("WebDriver is not initialized. Call initDriver() first.");
        }

        return webDriver;
    }

    public static void quitDriver() {

        WebDriver webDriver = driver.get();

        if (webDriver != null) {
            try {
                webDriver.quit();
            } finally {
                driver.remove();
            }
        }
    }
}