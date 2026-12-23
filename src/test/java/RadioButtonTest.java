
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RadioButtonTest {

    @Test
    public void handleRadioButtons() {

        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://demoqa.com/radio-button");

            WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

            // 1. Locate Yes radio button
            WebElement yesRadio = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.id("yesRadio")
                )
            );

            // 2. Locate Impressive radio button
            WebElement impressiveRadio = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.id("impressiveRadio")
                )
            );

            // 3. Check initial state
            System.out.println("Yes initially selected: " + yesRadio.isSelected());

            System.out.println("Impressive initially selected: "+ impressiveRadio.isSelected());

            // 4. Select Yes
            if (!yesRadio.isSelected()) {
                yesRadio.click();
            }

            Assert.assertTrue(yesRadio.isSelected());

            System.out.println("Yes radio button selected!");

            // 5. Select Impressive
            if (!impressiveRadio.isSelected()) {
                impressiveRadio.click();
            }

            Assert.assertTrue(impressiveRadio.isSelected());

            // 6. Verify Yes is now deselected
            Assert.assertFalse(yesRadio.isSelected());

            System.out.println("Impressive radio button selected!");
            System.out.println("Yes radio button deselected!");

            // 7. Verify displayed result
            WebElement result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.className("text-success")
                )
            );

            Assert.assertEquals(
                result.getText(),
                "Impressive"
            );

            System.out.println("Final result: " + result.getText());

        } finally {
            driver.quit();
        }
    }
}
