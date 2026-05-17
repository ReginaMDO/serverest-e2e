package com.qa.base;

import com.qa.extensions.FailureScreenshotExtension;
import com.qa.factory.DriverFactory;
import com.qa.utils.ConfigReader;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

@ExtendWith(FailureScreenshotExtension.class)
public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setup() {

        driver = DriverFactory.getDriver();

        driver.get(ConfigReader.getBaseUrl());
    }

    @AfterEach
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}
