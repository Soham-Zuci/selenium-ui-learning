
package alerts;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.JavaScriptAlertsPage;

public class JavaScriptPromptTest extends BaseTest {

    @Test
    public void enterTextAndAcceptPrompt() {

        driver.get(
            "https://the-internet.herokuapp.com/javascript_alerts"
        );

        JavaScriptAlertsPage alertPage =
            new JavaScriptAlertsPage(driver);

        alertPage.clickJsPrompt();

        Alert alert = alertPage.switchToAlert();

        Assert.assertEquals(
            alert.getText(),
            "I am a JS prompt"
        );

        alert.sendKeys("Captain Selenium");

        alert.accept();

        Assert.assertEquals(
            alertPage.getResultMessage(),
            "You entered: Captain Selenium"
        );
    }

    @Test
    public void dismissJavaScriptPrompt() {

        driver.get(
            "https://the-internet.herokuapp.com/javascript_alerts"
        );

        JavaScriptAlertsPage alertPage =
            new JavaScriptAlertsPage(driver);

        alertPage.clickJsPrompt();

        Alert alert = alertPage.switchToAlert();

        alert.dismiss();

        Assert.assertEquals(
            alertPage.getResultMessage(),
            "You entered: null"
        );
    }
}
