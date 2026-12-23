
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    @Test
    public void browserNavigation() {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            driver.get("https://www.google.com");

            System.out.println("Title: " + driver.getTitle());

            driver.navigate().to("https://www.wikipedia.org");

            System.out.println("Current URL: " + driver.getCurrentUrl());

            driver.navigate().back();

            System.out.println("After Back: " + driver.getCurrentUrl());

            driver.navigate().forward();

            System.out.println("After Forward: " + driver.getCurrentUrl());

            driver.navigate().refresh();

        } finally {
            driver.quit();
        }
    }
}
