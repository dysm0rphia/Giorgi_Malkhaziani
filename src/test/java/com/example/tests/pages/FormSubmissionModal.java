
package com.example.tests.pages;

import com.example.tests.utils.Waits;
import org.openqa.selenium.*;
import java.time.Duration;

public class FormSubmissionModal {
    private final WebDriver driver;
    private final Waits waits;

    private final By modal = By.cssSelector(".modal-content");

    public FormSubmissionModal(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver, Duration.ofSeconds(10));
    }

    public String getAllModalText() {
        return driver.findElement(modal).getText();
    }

    public boolean containsText(String text) {
        return getAllModalText().contains(text);
    }
}
