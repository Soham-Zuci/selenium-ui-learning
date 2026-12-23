
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        // Navigate to Login page
        driver.get("https://the-internet.herokuapp.com/login");

        // Create Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Enter credentials
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");

        // Click Login
        loginPage.clickLogin();

        // Validate result
        String actualMessage = loginPage.getFlashMessage();

        Assert.assertTrue(
            actualMessage.contains("You logged into a secure area!"),
            "Login success message was not displayed"
        );
    }
}
