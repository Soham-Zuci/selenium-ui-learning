
package alerts;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.JavaScriptAlertsPage;

public class JavaScriptConfirmTest extends BaseTest {

    @Test
    public void acceptJavaScriptConfirm() {

        driver.get(
            "https://the-internet.herokuapp.com/javascript_alerts"
        );

        JavaScriptAlertsPage alertPage =
            new JavaScriptAlertsPage(driver);

        alertPage.clickJsConfirm();

        Alert alert = alertPage.switchToAlert();

        Assert.assertEquals(
            alert.getText(),
            "I am a JS Confirm"
        );

        alert.accept();

        Assert.assertEquals(
            alertPage.getResultMessage(),
            "You clicked: Ok"
        );
    }

    @Test
    public void dismissJavaScriptConfirm() {

        driver.get(
            "https://the-internet.herokuapp.com/javascript_alerts"
        );

        JavaScriptAlertsPage alertPage =
            new JavaScriptAlertsPage(driver);

        alertPage.clickJsConfirm();

        Alert alert = alertPage.switchToAlert();

        alert.dismiss();

        Assert.assertEquals(
            alertPage.getResultMessage(),
            "You clicked: Cancel"
        );
    }
}
