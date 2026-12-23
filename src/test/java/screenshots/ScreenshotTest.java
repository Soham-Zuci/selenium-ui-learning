
package screenshots;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

public class ScreenshotTest {

    @Test
    public void captureScreenshot() throws Exception {

        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://the-internet.herokuapp.com/login");

            // Capture screenshot
            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Create destination folder
            Path destination = Path.of(
                    "target",
                    "screenshots"
            );

            Files.createDirectories(destination);

            // Save screenshot
            Files.copy(
                    screenshot.toPath(),
                    destination.resolve("login-page.png"),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot captured successfully!");

        } finally {

            driver.quit();
        }
    }
}
