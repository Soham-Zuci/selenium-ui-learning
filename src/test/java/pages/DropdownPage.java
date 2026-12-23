
package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DropdownPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By dropdown = By.id("dropdown");

    // Constructor
    public DropdownPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Get dropdown element after it becomes visible
    private WebElement getDropdownElement() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(dropdown)
        );
    }

    // Select using visible text
    public void selectByVisibleText(String text) {
        Select select = new Select(getDropdownElement());
        select.selectByVisibleText(text);
    }

    // Select using value
    public void selectByValue(String value) {
        Select select = new Select(getDropdownElement());
        select.selectByValue(value);
    }

    // Select using index
    public void selectByIndex(int index) {
        Select select = new Select(getDropdownElement());
        select.selectByIndex(index);
    }

    // Get selected option
    public String getSelectedOption() {
        Select select = new Select(getDropdownElement());
        return select.getFirstSelectedOption().getText();
    }

    // Get all options
    public List<WebElement> getAllOptions() {
        Select select = new Select(getDropdownElement());
        return select.getOptions();
    }

    // Check multiple selection support
    public boolean isMultiple() {
        Select select = new Select(getDropdownElement());
        return select.isMultiple();
    }
}
