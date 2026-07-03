package frames;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FramesTests extends BaseTest {
    @Test
    public void testFrames() {
        var framesPage = homepage.clickFrames();
        var nestedFramesPage = framesPage.clickNestedFrames();
        assertEquals(nestedFramesPage.getLeftFrameText(), "LEFT", "The text is incorrect");
        assertEquals(nestedFramesPage.getbottomFrameText(), "BOTTOM", "The text is incorrect");
    }


}
