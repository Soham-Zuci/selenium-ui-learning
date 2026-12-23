
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckboxesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By checkbox1 =
        By.xpath("//input[@type='checkbox'][1]");

    private By checkbox2 =
        By.xpath("//input[@type='checkbox'][2]");

    // Constructor
    public CheckboxesPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Get checkbox elements after they become visible
    private WebElement getCheckbox1() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(checkbox1)
        );
    }

    private WebElement getCheckbox2() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(checkbox2)
        );
    }

    // Check checkbox states
    public boolean isCheckbox1Selected() {
        return getCheckbox1().isSelected();
    }

    public boolean isCheckbox2Selected() {
        return getCheckbox2().isSelected();
    }

    // Select checkbox 1
    public void selectCheckbox1() {
        if (!isCheckbox1Selected()) {
            getCheckbox1().click();
        }
    }

    // Deselect checkbox 2
    public void deselectCheckbox2() {
        if (isCheckbox2Selected()) {
            getCheckbox2().click();
        }
    }
}
