package com.qa.extensions;

import com.qa.factory.DriverFactory;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;

public class FailureScreenshotExtension implements TestWatcher {

    private static final Logger log = LoggerFactory.getLogger(FailureScreenshotExtension.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {

        if (!DriverFactory.hasActiveDriver()) {
            return;
        }

        var driver = DriverFactory.getDriver();

        if (driver instanceof TakesScreenshot takesScreenshot) {

            log.warn("Teste falhou: [{}]. Capturando screenshot...", context.getDisplayName());

            byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);

            Allure.addAttachment(
                    "Screenshot - " + context.getDisplayName(),
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    "png"
            );
        }
    }
}
