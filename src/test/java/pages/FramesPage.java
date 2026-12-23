package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FramesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By nestedFramesLink = By.linkText("Nested Frames");
    private By topFrame = By.name("frame-top");
    private By bottomFrame = By.name("frame-bottom");
    private By leftFrame = By.name("frame-left");
    private By middleFrame = By.name("frame-middle");
    private By rightFrame = By.name("frame-right");
    private By frameBody = By.tagName("body");

    public FramesPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickNestedFrames() {
        driver.findElement(nestedFramesLink).click();
    }

    public void switchToTopFrame() {
        wait.until(
            ExpectedConditions.frameToBeAvailableAndSwitchToIt(topFrame)
        );
    }

    public void switchToBottomFrame() {
        wait.until(
            ExpectedConditions.frameToBeAvailableAndSwitchToIt(bottomFrame)
        );
    }

    public void switchToLeftFrame() {
        driver.switchTo().frame("frame-left");
    }

    public void switchToMiddleFrame() {
        driver.switchTo().frame("frame-middle");
    }

    public void switchToRightFrame() {
        driver.switchTo().frame("frame-right");
    }

    public String getFrameText() {
        return driver.findElement(frameBody).getText();
    }

    public void switchToMainContent() {
        driver.switchTo().defaultContent();
    }
}