package pages;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class PracticeFormPage {
    private WebDriver driver;

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("userEmail");
    private By genderMale = By.cssSelector("label[for='gender-radio-1']");
    private By mobile = By.id("userNumber");
    private By dobInput = By.id("dateOfBirthInput");
    private By hobbySports = By.cssSelector("label[for='hobbies-checkbox-1']");
    private By address = By.id("currentAddress");
    private By submitBtn = By.id("submit");
    private By submissionTable = By.className("table-responsive");

    public PracticeFormPage(WebDriver driver) { this.driver = driver; }

    @Step("Fill personal details: {first} {last}")
    public void fillPersonalDetails(String first, String last, String mail) {
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(email).sendKeys(mail);
    }

    @Step("Select Gender and Mobile")
    public void selectGenderAndMobile(String number) {
        driver.findElement(genderMale).click();
        driver.findElement(mobile).sendKeys(number);
    }

    @Step("Set Date of Birth: {day} {month} {year}")
    public void setDateOfBirth(String day, String month, String year) {
        driver.findElement(dobInput).click();
        new Select(driver.findElement(By.className("react-datepicker__month-select"))).selectByVisibleText(month);
        new Select(driver.findElement(By.className("react-datepicker__year-select"))).selectByVisibleText(year);
        driver.findElement(By.cssSelector(".react-datepicker__day--0" + day)).click();
    }

    @Step("Submit form with address: {addr}")
    public void submitForm(String addr) {
        driver.findElement(hobbySports).click();
        driver.findElement(address).sendKeys(addr);
        // Using JS click because often the banner hides the button on demoqa
        WebElement element = driver.findElement(submitBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public String getTableResult() { 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(submissionTable));
        return table.getText(); }
}