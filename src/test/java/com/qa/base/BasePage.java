package com.qa.base;

import com.qa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BasePage {

    protected WebDriver driver;
    protected final Logger log = LoggerFactory.getLogger(getClass());

    public BasePage(WebDriver driver) {

        this.driver = driver;
    }

    public void click(By locator) {

        WaitUtils.waitClickable(driver, locator);

        driver.findElement(locator).click();
    }

    public void write(By locator, String text) {

        WaitUtils.waitElement(driver, locator);

        driver.findElement(locator).sendKeys(text);
    }

    public String getText(By locator) {

        WaitUtils.waitElement(driver, locator);

        return driver.findElement(locator).getText();
    }
}
