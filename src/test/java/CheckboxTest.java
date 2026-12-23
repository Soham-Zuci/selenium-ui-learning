
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckboxesPage;

public class CheckboxTest extends BaseTest {

    @Test
    public void handleCheckboxes() {

        driver.get(
            "https://the-internet.herokuapp.com/checkboxes"
        );

        CheckboxesPage checkboxesPage =
            new CheckboxesPage(driver, wait);

        // 1. Check initial states
        boolean checkbox1Initial =
            checkboxesPage.isCheckbox1Selected();

        boolean checkbox2Initial =
            checkboxesPage.isCheckbox2Selected();

        System.out.println(
            "Checkbox 1 initial state: " + checkbox1Initial
        );

        System.out.println(
            "Checkbox 2 initial state: " + checkbox2Initial
        );

        Assert.assertFalse(checkbox1Initial);
        Assert.assertTrue(checkbox2Initial);

        // 2. Select Checkbox 1
        checkboxesPage.selectCheckbox1();

        Assert.assertTrue(
            checkboxesPage.isCheckbox1Selected()
        );

        System.out.println(
            "Checkbox 1 selected successfully!"
        );

        // 3. Deselect Checkbox 2
        checkboxesPage.deselectCheckbox2();

        Assert.assertFalse(
            checkboxesPage.isCheckbox2Selected()
        );

        System.out.println(
            "Checkbox 2 deselected successfully!"
        );

        // 4. Verify final states
        System.out.println(
            "Checkbox 1 final state: "
            + checkboxesPage.isCheckbox1Selected()
        );

        System.out.println(
            "Checkbox 2 final state: "
            + checkboxesPage.isCheckbox2Selected()
        );
    }
}
