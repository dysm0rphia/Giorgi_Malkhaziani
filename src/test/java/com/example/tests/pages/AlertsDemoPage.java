
package com.example.tests.pages;

import com.example.tests.utils.Waits;
import org.openqa.selenium.*;
import java.time.Duration;

public class AlertsDemoPage {
    private final WebDriver driver;
    private final Waits waits;

    public static final String URL = "https://demo.automationtesting.in/Alerts.html";

    private final By alertWithTextboxTab = By.xpath("//a[contains(text(),'Alert with Textbox')]");
    private final By promptBoxButton = By.cssSelector("button[onclick='promptbox()']");
    private final By demoText = By.id("demo1");

    public AlertsDemoPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver, Duration.ofSeconds(10));
    }

    public void open() { driver.get(URL); }

    public void goToAlertWithTextbox() {
        waits.waitForClickable(alertWithTextboxTab).click();
    }

    public void clickPromptButton() {
        waits.waitForClickable(promptBoxButton).click();
    }

    public String getResultText() {
        return waits.waitForVisible(demoText).getText();
    }
}
