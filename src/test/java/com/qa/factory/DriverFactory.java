package com.qa.factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DriverFactory {

    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static WebDriver getDriver() {

        if (driverThreadLocal.get() == null) {

            log.info("Inicializando WebDriver para a thread: {}", Thread.currentThread().getName());

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--disable-prompt-on-repost");
            options.addArguments("--disable-password-generation");

            options.setExperimentalOption(
                    "useAutomationExtension",
                    false
            );

            options.setExperimentalOption(
                    "excludeSwitches",
                    new String[]{"enable-automation"}
            );

            driverThreadLocal.set(new ChromeDriver(options));
            driverThreadLocal.get().manage().window().maximize();
        }

        return driverThreadLocal.get();
    }

    public static boolean hasActiveDriver() {

        return driverThreadLocal.get() != null;
    }

    public static void quitDriver() {

        if (driverThreadLocal.get() != null) {

            log.info("Encerrando WebDriver para a thread: {}", Thread.currentThread().getName());

            driverThreadLocal.get().quit();
            driverThreadLocal.remove();
        }
    }
}
