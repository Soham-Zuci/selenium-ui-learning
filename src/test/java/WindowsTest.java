
package tests;

import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.WindowsPage;

public class WindowsTest extends BaseTest {

    @Test
    public void handleMultipleWindows() {

        driver.get(
            "https://the-internet.herokuapp.com/windows"
        );

        WindowsPage windowsPage =
            new WindowsPage(driver, wait);

        // 1. Capture parent window
        String parentWindow =
            windowsPage.getParentWindow();

        System.out.println(
            "Parent Window: " + parentWindow
        );

        // 2. Open new window
        windowsPage.clickOpenNewWindow();

        // 3. Wait for new window
        windowsPage.waitForNewWindow(2);

        // 4. Retrieve all window handles
        Set<String> allWindows =
            windowsPage.getAllWindows();

        Assert.assertEquals(allWindows.size(), 2);

        // 5. Switch to child window
        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {

                windowsPage.switchToWindow(window);
                break;
            }
        }

        // 6. Validate child window
        Assert.assertEquals(
            windowsPage.getPageTitle(),
            "New Window"
        );

        System.out.println(
            "Child Window Title: " + windowsPage.getPageTitle()
        );

        System.out.println(
            "Child Window URL: " + windowsPage.getCurrentUrl()
        );

        // 7. Switch back to parent
        windowsPage.switchToWindow(parentWindow);

        Assert.assertTrue(
            windowsPage.getCurrentUrl().contains("/windows")
        );

        System.out.println(
            "Successfully returned to parent window!"
        );
    }
}
