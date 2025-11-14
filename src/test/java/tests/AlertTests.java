package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests extends BaseTest {

    @Test
    public void alertTextboxTest() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();
        driver.findElement(By.cssSelector("button.btn.btn-info")).click();

        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Jumberi Kilasonia");
        alert.accept();

        String result = driver.findElement(By.id("demo1")).getText();

        Assert.assertTrue(result.contains("Jumberi Kilasonia"));
    }
}
