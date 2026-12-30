
package com.aquib.fintest.driver;

import com.aquib.fintest.config.ConfigReader;
import com.aquib.fintest.utils.LoggerUtil;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.Logger;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final ConfigReader config = new ConfigReader();
    private static final Logger logger = LoggerUtil.getLogger(DriverFactory.class);

    public static void initDriver() {
        logger.info("Browser initialization started");

        if (driver.get() != null) {
            quitDriver();
        }

        String browser = config.getProperty("browser").trim().toLowerCase();

        WebDriver webDriver;

        switch (browser) {
            case "chrome":
                webDriver = new ChromeDriver(chromeOptions());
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

        try {
            webDriver.manage().window().maximize();
            logger.info("Browser initialized successfully: {}", browser);
        } catch (RuntimeException e) {
            driver.remove();
            webDriver.quit();
            throw e;
        }
    }

    private static ChromeOptions chromeOptions() {
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        boolean headless = Boolean.parseBoolean(config.getProperty("headless"));

        if (headless) {
            options.addArguments("--headless=new");
        }

        return options;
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
                logger.info("Closing browser session");
                webDriver.quit();
            } finally {
                driver.remove();
            }
        }
    }
}