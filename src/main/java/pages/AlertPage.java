package pages;
import io.qameta.allure.Step;
import org.openqa.selenium.*;

public class AlertPage {
    private WebDriver driver;
    private By alertWithTextboxTab = By.xpath("//a[contains(text(),'Alert with Textbox')]");
    private By promptButton = By.cssSelector("button.btn.btn-info");
    private By resultText = By.id("demo1");

    public AlertPage(WebDriver driver) { this.driver = driver; }

    @Step("Click on Alert with Textbox tab")
    public void clickAlertWithTextbox() { driver.findElement(alertWithTextboxTab).click(); }

    @Step("Enter name in prompt: {name}")
    public void enterNameInPrompt(String name) {
        driver.findElement(promptButton).click();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(name);
        alert.accept();
    }

    public String getResultText() { return driver.findElement(resultText).getText(); }
}