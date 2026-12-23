
package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.When;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

import java.util.Set;
import org.testng.Assert;

import pages.LoginPage;
import pages.DropdownPage;
import pages.CheckboxesPage;
import pages.JavaScriptAlertsPage;
import pages.WindowsPage;
import pages.FramesPage;

public class WhenSteps {

    private TestContext context;

    public WhenSteps(TestContext context) {
        this.context = context;
    }

    // LOGIN

    @When("the user enters valid username and password")
    public void userEntersValidCredentials() {

        LoginPage loginPage =
            new LoginPage(context.getDriver());

        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");
    }

    @When("the user clicks the login button")
    public void userClicksLoginButton() {

        LoginPage loginPage =
            new LoginPage(context.getDriver());

        loginPage.clickLogin();
    }

    // DROPDOWN

    @When("the user selects {string} using visible text")
    public void selectUsingVisibleText(String text) {

        DropdownPage dropdownPage =
            new DropdownPage(
                context.getDriver(),
                context.getWait()
            );

        dropdownPage.selectByVisibleText(text);
    }

    @When("the user selects an option using value {string}")
    public void selectUsingValue(String value) {

        DropdownPage dropdownPage =
            new DropdownPage(
                context.getDriver(),
                context.getWait()
            );

        dropdownPage.selectByValue(value);
    }

    @When("the user selects an option using index {int}")
    public void selectUsingIndex(int index) {

        DropdownPage dropdownPage =
            new DropdownPage(
                context.getDriver(),
                context.getWait()
            );

        dropdownPage.selectByIndex(index);
    }

    // CHECKBOXES

    @When("the user selects checkbox 1")
    public void selectCheckbox1() {

        CheckboxesPage checkboxesPage =
            new CheckboxesPage(
                context.getDriver(),
                context.getWait()
            );

        checkboxesPage.selectCheckbox1();
    }

    @When("the user deselects checkbox 2")
    public void deselectCheckbox2() {

        CheckboxesPage checkboxesPage =
            new CheckboxesPage(
                context.getDriver(),
                context.getWait()
            );

        checkboxesPage.deselectCheckbox2();
    }

    // JAVASCRIPT ALERTS

    @When("the user clicks the JavaScript alert button")
    public void clickJavaScriptAlert() {

        JavaScriptAlertsPage alertsPage =
            new JavaScriptAlertsPage(context.getDriver());

        alertsPage.clickJsAlert();
    }
    @When("the user verifies the alert text")
    public void verifyAlertText() {

    JavaScriptAlertsPage alertsPage =
        new JavaScriptAlertsPage(context.getDriver());

    Alert alert = alertsPage.switchToAlert();

    Assert.assertEquals(
        alert.getText(),
        "I am a JS Alert"
    );
    }

    @When("the user clicks the JavaScript confirm button")
    public void clickJavaScriptConfirm() {

        JavaScriptAlertsPage alertsPage =
            new JavaScriptAlertsPage(context.getDriver());

        alertsPage.clickJsConfirm();
    }

    @When("the user clicks the JavaScript prompt button")
    public void clickJavaScriptPrompt() {

        JavaScriptAlertsPage alertsPage =
            new JavaScriptAlertsPage(context.getDriver());

        alertsPage.clickJsPrompt();
    }

    @When("the user accepts the alert")
    public void acceptAlert() {

        Alert alert = context.getDriver()
            .switchTo().alert();

        alert.accept();
    }

    @When("the user dismisses the alert")
    public void dismissAlert() {

        Alert alert = context.getDriver()
            .switchTo().alert();

        alert.dismiss();
    }

    @When("the user enters {string} into the prompt and accepts it")
    public void enterTextIntoPrompt(String text) {

        Alert alert = context.getDriver()
            .switchTo().alert();

        alert.sendKeys(text);
        alert.accept();
    }
    @When("the user verifies the confirm text")
    public void verifyConfirmText() {

    JavaScriptAlertsPage alertsPage =
        new JavaScriptAlertsPage(context.getDriver());

    Alert alert = alertsPage.switchToAlert();
    Assert.assertEquals(
        alert.getText(),
        "I am a JS Confirm"
    );
    }
    @When("the user verifies the prompt text")
    public void verifyPromptText() {

    JavaScriptAlertsPage alertsPage =
        new JavaScriptAlertsPage(context.getDriver());

    Alert alert = alertsPage.switchToAlert();

    Assert.assertEquals(
        alert.getText(),
        "I am a JS prompt"
    );
    }

    // WINDOWS
    @When("the user opens a new browser window")
    public void openNewBrowserWindow() {

    WindowsPage windowsPage =
        new WindowsPage(
            context.getDriver(),
            context.getWait()
        );

    String parentWindow =
        windowsPage.getParentWindow();

    context.setParentWindow(parentWindow);

    windowsPage.clickOpenNewWindow();

    windowsPage.waitForNewWindow(2);

    Set<String> allWindows =
        windowsPage.getAllWindows();

    for (String window : allWindows) {

        if (!window.equals(parentWindow)) {

            windowsPage.switchToWindow(window);
            break;
        }
    }
    }
    
    @When("the user switches back to the parent window")
    public void switchBackToParentWindow() {

    WindowsPage windowsPage =
        new WindowsPage(
            context.getDriver(),
            context.getWait()
        );

    windowsPage.switchToWindow(
        context.getParentWindow()
    );
    }
    
    // FRAMES

    @When("the user opens nested frames")
    public void openNestedFrames() {

        FramesPage framesPage =
            new FramesPage(
                context.getDriver(),
                context.getWait()
            );

        framesPage.clickNestedFrames();
    }

    @When("the user switches to the left nested frame")
    public void switchToLeftNestedFrame() {

        FramesPage framesPage =
            new FramesPage(
                context.getDriver(),
                context.getWait()
            );

        framesPage.switchToTopFrame();
        framesPage.switchToLeftFrame();
    }

    @When("the user switches to the bottom frame")
    public void switchToBottomFrame() {

        FramesPage framesPage =
            new FramesPage(
                context.getDriver(),
                context.getWait()
            );

        framesPage.switchToBottomFrame();
    }
    @When("the user switches to the middle nested frame")
    public void switchToMiddleNestedFrame() {

    FramesPage framesPage =
        new FramesPage(context.getDriver(), context.getWait());

    framesPage.switchToTopFrame();
    framesPage.switchToMiddleFrame();
    }
    @When("the user returns to the main content")
    public void returnToMainContent() {

    FramesPage framesPage =
        new FramesPage(context.getDriver(), context.getWait());

    framesPage.switchToMainContent();
    }

}

