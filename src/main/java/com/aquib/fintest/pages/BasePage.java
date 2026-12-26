
package com.aquib.fintest.pages;

import com.aquib.fintest.config.ConfigReader;
import org.apache.logging.log4j.Logger;
import com.aquib.fintest.utils.LoggerUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected final Logger logger = LoggerUtil.getLogger(getClass());

    public BasePage(WebDriver driver) {

        this.driver = driver;

        ConfigReader config = new ConfigReader();

        int waitDuration = Integer.parseInt(
                config.getProperty("explicit.wait")
        );

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(waitDuration)
        );
    }

    public WebElement waitForVisibility(By locator) {
        logger.info("Waiting for element visibility: {}", locator);
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public WebElement waitForClickability(By locator) {
        logger.info("Waiting for element to be clickable: {}", locator);
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    public void click(By locator) {
        logger.info("Clicking element: {}", locator);
        waitForClickability(locator).click();
    }

    public void sendKeys(By locator, String text) {
        logger.info("Entering text into element: {}", locator);
        waitForVisibility(locator).sendKeys(text);
    }

    public void clearAndSendKeys(By locator, String text) {
        logger.info("Clearing and entering text into element: {}", locator);
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        logger.info("Retrieving text from element: {}", locator);
        return waitForVisibility(locator).getText();
    }

    public String getAttribute(By locator, String attribute) {
        logger.info("Retrieving attribute '{}' from element: {}", attribute, locator);
        return waitForVisibility(locator).getAttribute(attribute);
    }

    public boolean isDisplayed(By locator) {
        logger.info("Checking element visibility: {}", locator);
        try {
            waitForVisibility(locator);
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public void waitForInvisibility(By locator) {
        logger.info("Waiting for element invisibility: {}", locator);
        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    public void scrollToElement(By locator) {
        logger.info("Scrolling to element: {}", locator);

        WebElement element = waitForVisibility(locator);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element
        );
    }

    public String getPageTitle() {
        logger.info("Retrieving page title");
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        logger.info("Retrieving current URL");
        return driver.getCurrentUrl();
    }

    public void navigateTo(String url) {
        logger.info("Navigating to URL: {}", url);
        driver.get(url);
    }
}
