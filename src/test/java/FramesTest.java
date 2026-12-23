package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FramesPage;

public class FramesTest extends BaseTest {

    @Test
    public void handleNestedFrames() {

        driver.get("https://the-internet.herokuapp.com/frames");

        FramesPage framesPage = new FramesPage(driver, wait);

        // Open Nested Frames
        framesPage.clickNestedFrames();

        // Switch to Top Frame
        framesPage.switchToTopFrame();

        // Switch to Left Frame
        framesPage.switchToLeftFrame();

        String leftText = framesPage.getFrameText();

        System.out.println("Left Frame Text: " + leftText);
        Assert.assertEquals(leftText, "LEFT");

        // Return to Top Frame
        framesPage.switchToMainContent();
        framesPage.switchToTopFrame();

        // Switch to Middle Frame
        framesPage.switchToMiddleFrame();

        String middleText = framesPage.getFrameText();

        System.out.println("Middle Frame Text: " + middleText);
        Assert.assertEquals(middleText, "MIDDLE");

        // Return to Main Page
        framesPage.switchToMainContent();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/nested_frames"),
            "Did not return to the main page"
        );
    }
}