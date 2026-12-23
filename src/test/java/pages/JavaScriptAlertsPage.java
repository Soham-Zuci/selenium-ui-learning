
package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JavaScriptAlertsPage {

    private WebDriver driver;

    // Locators
    private By jsAlertButton =
        By.xpath("//button[text()='Click for JS Alert']");

    private By jsConfirmButton =
        By.xpath("//button[text()='Click for JS Confirm']");

    private By jsPromptButton =
        By.xpath("//button[text()='Click for JS Prompt']");

    private By resultMessage =
        By.id("result");

    // Constructor
    public JavaScriptAlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Button interactions
    public void clickJsAlert() {
        driver.findElement(jsAlertButton).click();
    }

    public void clickJsConfirm() {
        driver.findElement(jsConfirmButton).click();
    }

    public void clickJsPrompt() {
        driver.findElement(jsPromptButton).click();
    }

    // Alert interactions
    public Alert switchToAlert() {
        return driver.switchTo().alert();
    }

    public String getResultMessage() {
        return driver.findElement(resultMessage).getText();
    }
}
