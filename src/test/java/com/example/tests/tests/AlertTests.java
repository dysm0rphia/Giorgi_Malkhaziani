
package com.example.tests.tests;

import com.example.tests.base.BaseTest;
import com.example.tests.pages.AlertsDemoPage;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {

    @Test
    public void promptAlertTest() {
        AlertsDemoPage page = new AlertsDemoPage(driver);
        page.open();

        page.goToAlertWithTextbox();
        page.clickPromptButton();

        Alert alert = driver.switchTo().alert();
        String input = "John Doe";
        alert.sendKeys(input);
        alert.accept();

        String result = page.getResultText();
        Assert.assertTrue(result.contains(input));
    }
}
