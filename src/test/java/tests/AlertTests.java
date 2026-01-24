package tests;
import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

@Epic("Homework 3")
@Feature("Alert Handling")
public class AlertTests extends BaseTest {
    @Test
    @Description("Verify prompt alert textbox")
    public void alertTextboxTest() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
        AlertPage alertPage = new AlertPage(driver);
        alertPage.clickAlertWithTextbox();
        alertPage.enterNameInPrompt("Jumberi Kilasonia");
        Assert.assertTrue(alertPage.getResultText().contains("Jumberi Kilasonia"));
    }
}