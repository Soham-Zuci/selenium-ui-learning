
package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.Then;

import org.testng.Assert;
import java.util.List;
import org.openqa.selenium.WebElement;
import pages.LoginPage;
import pages.DropdownPage;
import pages.CheckboxesPage;
import pages.JavaScriptAlertsPage;
import pages.WindowsPage;
import pages.FramesPage;

public class ThenSteps {

    private TestContext context;

    public ThenSteps(TestContext context) {
        this.context = context;
    }

    // LOGIN

    @Then("the user should see the successful login message")
    public void userShouldSeeSuccessfulLoginMessage() {

        LoginPage loginPage =
            new LoginPage(context.getDriver());

        String actualMessage =
            loginPage.getFlashMessage();

        Assert.assertTrue(
            actualMessage.contains(
                "You logged into a secure area!"
            ),
            "Login success message was not displayed"
        );
    }

    // DROPDOWN

    @Then("the selected dropdown option should be {string}")
    public void verifySelectedDropdownOption(String expected) {

        DropdownPage dropdownPage =
            new DropdownPage(
                context.getDriver(),
                context.getWait()
            );

        String actual =
            dropdownPage.getSelectedOption();

        Assert.assertEquals(
            actual,
            expected,
            "Incorrect dropdown option selected"
        );
    }

    @Then("the dropdown should not support multiple selections")
    public void verifyDropdownIsNotMultiple() {

        DropdownPage dropdownPage =
            new DropdownPage(
                context.getDriver(),
                context.getWait()
            );

        Assert.assertFalse(
            dropdownPage.isMultiple(),
            "Dropdown unexpectedly supports multiple selections"
        );
    }
    @Then("the dropdown should contain all available options")
    public void verifyAllDropdownOptions() {

    DropdownPage dropdownPage =
        new DropdownPage(context.getDriver(), context.getWait());

    List<WebElement> options = dropdownPage.getAllOptions();

    Assert.assertEquals(options.size(), 3);

    Assert.assertEquals(
        options.get(0).getText(),
        "Please select an option"
    );
    Assert.assertEquals(
        options.get(1).getText(),
        "Option 1"
    );
    Assert.assertEquals(
        options.get(2).getText(),
        "Option 2"
    );
    }

    // CHECKBOXES

    @Then("checkbox 1 should be selected")
    public void verifyCheckbox1Selected() {

        CheckboxesPage checkboxesPage =
            new CheckboxesPage(
                context.getDriver(),
                context.getWait()
            );

        Assert.assertTrue(
            checkboxesPage.isCheckbox1Selected(),
            "Checkbox 1 should be selected"
        );
    }

    @Then("checkbox 2 should not be selected")
    public void verifyCheckbox2NotSelected() {

        CheckboxesPage checkboxesPage =
            new CheckboxesPage(
                context.getDriver(),
                context.getWait()
            );

        Assert.assertFalse(
            checkboxesPage.isCheckbox2Selected(),
            "Checkbox 2 should not be selected"
        );
    }
    @Then("checkbox 1 should not be selected")
    public void verifyCheckbox1NotSelected() {

    CheckboxesPage checkboxesPage =
        new CheckboxesPage(context.getDriver(), context.getWait());

        Assert.assertFalse(
        checkboxesPage.isCheckbox1Selected(),
        "Checkbox 1 should initially be unchecked"
    );
    }

    @Then("checkbox 2 should be selected")
    public void verifyCheckbox2InitiallySelected() {

    CheckboxesPage checkboxesPage =
        new CheckboxesPage(context.getDriver(), context.getWait());

        Assert.assertTrue(
        checkboxesPage.isCheckbox2Selected(),
        "Checkbox 2 should initially be checked"
    );
    }

    // JAVASCRIPT ALERTS

    @Then("the alert result should be {string}")
    public void verifyAlertResult(String expected) {

        JavaScriptAlertsPage alertsPage =
            new JavaScriptAlertsPage(context.getDriver());

        String actual =
            alertsPage.getResultMessage();

        Assert.assertEquals(
            actual,
            expected,
            "Unexpected JavaScript alert result"
        );
    }

    // WINDOWS

    @Then("the new window title should be {string}")
    public void verifyNewWindowTitle(String expected) {

        WindowsPage windowsPage =
            new WindowsPage(
                context.getDriver(),
                context.getWait()
            );

        Assert.assertEquals(
            windowsPage.getPageTitle(),
            expected,
            "New browser window title did not match"
        );
    }
    @Then("exactly two browser windows should be open")
    public void verifyWindowCount() {

    WindowsPage windowsPage =
        new WindowsPage(
            context.getDriver(),
            context.getWait()
        );

    Assert.assertEquals(windowsPage.getAllWindows().size(),2,
        "Expected exactly two browser windows"
    );
    }
    @Then("the parent window URL should contain {string}")
    public void verifyParentWindowUrl(String expectedUrl) {

    WindowsPage windowsPage =
        new WindowsPage(
            context.getDriver(),
            context.getWait()
        );

    Assert.assertTrue(
        windowsPage.getCurrentUrl().contains(expectedUrl),
        "Parent window URL did not contain: " + expectedUrl
    );
    }

    // FRAMES

    @Then("the frame should display {string}")
    public void verifyFrameText(String expected) {

        FramesPage framesPage =
            new FramesPage(
                context.getDriver(),
                context.getWait()
            );

        String actual =
            framesPage.getFrameText().trim();

        Assert.assertEquals(
            actual,
            expected,
            "Frame text did not match"
        );

        framesPage.switchToMainContent();
    }
    @Then("the current URL should contain {string}")
    public void verifyCurrentUrl(String expectedUrl) {

    Assert.assertTrue(
        context.getDriver().getCurrentUrl().contains(expectedUrl),
        "Expected URL to contain: " + expectedUrl
    );
    }
}
