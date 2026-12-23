
package alerts;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.JavaScriptAlertsPage;

public class JavaScriptAlertTest extends BaseTest {

    @Test
    public void acceptJavaScriptAlert() {

        driver.get(
            "https://the-internet.herokuapp.com/javascript_alerts"
        );

        JavaScriptAlertsPage alertPage =
            new JavaScriptAlertsPage(driver);

        // Click JS Alert
        alertPage.clickJsAlert();

        // Switch to alert
        Alert alert = alertPage.switchToAlert();

        // Validate alert text
        Assert.assertEquals(
            alert.getText(),
            "I am a JS Alert"
        );

        // Accept alert
        alert.accept();

        // Validate result
        Assert.assertEquals(
            alertPage.getResultMessage(),
            "You successfully clicked an alert"
        );
    }
}
