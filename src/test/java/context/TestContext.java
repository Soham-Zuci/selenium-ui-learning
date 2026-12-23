
package context;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestContext {

    private WebDriver driver;
    private WebDriverWait wait;

    public void initializeDriver() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    public WebDriver getDriver() {
        return driver;
    }

    public WebDriverWait getWait() {
        return wait;
    }

    public void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
        }
    }
    private String parentWindow;

    public void setParentWindow(String parentWindow) {
    this.parentWindow = parentWindow;
    }

    public String getParentWindow() {
    return parentWindow;
    }
}

