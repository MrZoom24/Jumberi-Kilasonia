package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests extends BaseTest {

    @Test
    public void fillFormTest() {

        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName")).sendKeys("Jumberi");
        driver.findElement(By.id("lastName")).sendKeys("Kilasonia");
        driver.findElement(By.id("userEmail")).sendKeys("test@gmail.com");

        // gender
        driver.findElement(By.cssSelector("label[for='gender-radio-1']")).click();

        // mobile
        driver.findElement(By.id("userNumber")).sendKeys("568888888");

        // birth date (scroll needed)
        WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
        dob.click();
        new Select(driver.findElement(By.className("react-datepicker__month-select"))).selectByVisibleText("May");
        new Select(driver.findElement(By.className("react-datepicker__year-select"))).selectByVisibleText("2000");
        driver.findElement(By.cssSelector(".react-datepicker__day--010")).click();

        // hobby
        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")).click();

        // address
        driver.findElement(By.id("currentAddress")).sendKeys("Tbilisi");

        // submit
        driver.findElement(By.id("submit")).click();

        // assert popup values
        WebElement table = driver.findElement(By.className("table-responsive"));
        String text = table.getText();

        Assert.assertTrue(text.contains("Jumberi Kilasonia"));
        Assert.assertTrue(text.contains("test@gmail.com"));
        Assert.assertTrue(text.contains("Male"));
        Assert.assertTrue(text.contains("568888888"));
        Assert.assertTrue(text.contains("10 May,2000"));
        Assert.assertTrue(text.contains("Sports"));
        Assert.assertTrue(text.contains("Tbilisi"));
    }
}
