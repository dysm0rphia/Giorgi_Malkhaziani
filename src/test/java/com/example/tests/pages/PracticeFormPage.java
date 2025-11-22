
package com.example.tests.pages;

import com.example.tests.utils.Waits;
import org.openqa.selenium.*;

import java.time.Duration;

public class PracticeFormPage {
    private final WebDriver driver;
    private final Waits waits;

    public static final String URL = "https://demoqa.com/automation-practice-form";

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.waits = new Waits(driver, Duration.ofSeconds(10));
    }

    private final By firstName = By.id("firstName");
    private final By lastName = By.id("lastName");
    private final By email = By.id("userEmail");
    private final By genderMale = By.cssSelector("input[name='gender'][value='Male']");
    private final By genderFemale = By.cssSelector("input[name='gender'][value='Female']");
    private final By mobile = By.id("userNumber");
    private final By dateOfBirthInput = By.id("dateOfBirthInput");
    private final By hobbiesReading = By.cssSelector("label[for='hobbies-checkbox-2']");
    private final By currentAddress = By.id("currentAddress");
    private final By submitBtn = By.id("submit");
    private final By modal = By.cssSelector(".modal-content");

    public void open() {
        driver.get(URL);
        ((JavascriptExecutor) driver).executeScript("document.querySelector('#fixedban')?.remove();");
    }

    public void setFirstName(String f) {
        driver.findElement(firstName).sendKeys(f);
    }

    public void setLastName(String l) {
        driver.findElement(lastName).sendKeys(l);
    }

    public void setEmail(String e) {
        driver.findElement(email).sendKeys(e);
    }

    public void chooseGender(String gender) {
        if (gender.equalsIgnoreCase("Male"))
            driver.findElement(genderMale).click();
        else driver.findElement(genderFemale).click();
    }

    public void setMobile(String m) {
        driver.findElement(mobile).sendKeys(m);
    }

    public void setDateOfBirth(String dob) {
        WebElement el = driver.findElement(dateOfBirthInput);
        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(dob);
        el.sendKeys(Keys.ENTER);
    }

    public void clickHobbyReading() {
        driver.findElement(hobbiesReading).click();
    }

    public void setCurrentAddress(String addr) {
        driver.findElement(currentAddress).sendKeys(addr);
    }

    public void submitForm() {
        WebElement btn = driver.findElement(submitBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public FormSubmissionModal getModal() {
        waits.waitForVisible(modal);
        return new FormSubmissionModal(driver);
    }
}
