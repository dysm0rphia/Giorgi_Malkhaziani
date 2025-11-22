
package com.example.tests.tests;

import com.example.tests.base.BaseTest;
import com.example.tests.pages.FormSubmissionModal;
import com.example.tests.pages.PracticeFormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends BaseTest {

    @Test
    public void submitPracticeFormAndVerifyModal() {
        PracticeFormPage form = new PracticeFormPage(driver);
        form.open();

        String first = "John";
        String last = "Doe";
        String email = "john.doe@test.com";
        String mobile = "1234567890";
        String dob = "10 Jan 1990";
        String address = "123 Fake Street";

        form.setFirstName(first);
        form.setLastName(last);
        form.setEmail(email);
        form.chooseGender("Male");
        form.setMobile(mobile);
        form.setDateOfBirth(dob);
        form.clickHobbyReading();
        form.setCurrentAddress(address);

        form.submitForm();

        FormSubmissionModal modal = form.getModal();
        String modalText = modal.getAllModalText();

        Assert.assertTrue(modalText.contains(first));
        Assert.assertTrue(modalText.contains(last));
        Assert.assertTrue(modalText.contains(email));
        Assert.assertTrue(modalText.contains(mobile));
        Assert.assertTrue(modalText.contains(address));
    }
}
