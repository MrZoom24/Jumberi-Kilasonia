package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.PracticeFormPage;

@Epic("User Interactions")
@Feature("Forms")
public class FormTests extends BaseTest {

    @Test
    @Description("Verify that the automation practice form can be filled and submitted correctly.")
    @Severity(SeverityLevel.CRITICAL)
    public void fillFormTest() {
        driver.get("https://demoqa.com/automation-practice-form");
        PracticeFormPage formPage = new PracticeFormPage(driver);

        formPage.fillPersonalDetails("Jumberi", "Kilasonia", "test@gmail.com");
        formPage.selectGenderAndMobile("568888888");
        formPage.setDateOfBirth("10", "May", "2000");
        formPage.submitForm("Tbilisi");

        String text = formPage.getTableResult();

        Assert.assertTrue(text.contains("Jumberi Kilasonia"));
        Assert.assertTrue(text.contains("test@gmail.com"));
        Assert.assertTrue(text.contains("Male"));
        Assert.assertTrue(text.contains("568888888"));
        Assert.assertTrue(text.contains("10 May,2000"));
        Assert.assertTrue(text.contains("Sports"));
        Assert.assertTrue(text.contains("Tbilisi"));
    }
}