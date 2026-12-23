
package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.Given;

public class GivenSteps {

    private TestContext context;

    public GivenSteps(TestContext context) {
        this.context = context;
    }

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        context.getDriver().get(
            "https://the-internet.herokuapp.com/login"
        );
    }

    @Given("the user is on the dropdown page")
    public void userIsOnDropdownPage() {
        context.getDriver().get(
            "https://the-internet.herokuapp.com/dropdown"
        );
    }

    @Given("the user is on the checkboxes page")
    public void userIsOnCheckboxesPage() {
        context.getDriver().get(
            "https://the-internet.herokuapp.com/checkboxes"
        );
    }

    @Given("the user is on the JavaScript alerts page")
    public void userIsOnJavaScriptAlertsPage() {
        context.getDriver().get(
            "https://the-internet.herokuapp.com/javascript_alerts"
        );
    }

    @Given("the user is on the windows page")
    public void userIsOnWindowsPage() {
        context.getDriver().get(
            "https://the-internet.herokuapp.com/windows"
        );
    }

    @Given("the user is on the frames page")
    public void userIsOnFramesPage() {
        context.getDriver().get(
            "https://the-internet.herokuapp.com/frames"
        );
    }
}
