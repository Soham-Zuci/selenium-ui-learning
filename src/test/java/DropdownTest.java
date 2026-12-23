
package tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DropdownPage;

public class DropdownTest extends BaseTest {

    @Test
    public void handleDropdown() {

        driver.get(
            "https://the-internet.herokuapp.com/dropdown"
        );

        DropdownPage dropdownPage =
            new DropdownPage(driver, wait);

        // 1. Select using visible text
        dropdownPage.selectByVisibleText("Option 1");

        String selectedOption =
            dropdownPage.getSelectedOption();

        Assert.assertEquals(selectedOption, "Option 1");

        System.out.println("Selected using visible text: " + selectedOption);

        // 2. Select using value
        dropdownPage.selectByValue("2");

        selectedOption =
            dropdownPage.getSelectedOption();

        Assert.assertEquals(selectedOption, "Option 2");

        System.out.println("Selected using value: " + selectedOption);

        // 3. Select using index
        dropdownPage.selectByIndex(1);

        selectedOption =
            dropdownPage.getSelectedOption();

        Assert.assertEquals(selectedOption, "Option 1");

        System.out.println("Selected using index: " + selectedOption);

        // 4. Retrieve all dropdown options
        List<WebElement> options =
            dropdownPage.getAllOptions();

        System.out.println("\nAll available dropdown options:");

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        // 5. Check multiple selection support
        boolean isMultiple = dropdownPage.isMultiple();

        System.out.println("\nIs dropdown multiple select? " + isMultiple);

        Assert.assertFalse(isMultiple);
    }
}
