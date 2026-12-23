
package pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By clickHereLink =
        By.linkText("Click Here");

    // Constructor
    public WindowsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Get current window handle
    public String getParentWindow() {
        return driver.getWindowHandle();
    }

    // Click to open new window
    public void clickOpenNewWindow() {
        driver.findElement(clickHereLink).click();
    }

    // Get all window handles
    public Set<String> getAllWindows() {
        return driver.getWindowHandles();
    }

    // Switch to a particular window
    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    // Wait until a new window is available
    public void waitForNewWindow(int numberOfWindows) {
        wait.until(
            ExpectedConditions.numberOfWindowsToBe(numberOfWindows)
        );
    }

    // Get current page title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Get current URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
