package hovers;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class HoverTests extends BaseTest {

    @Test
    public void testHovers() {
        var hoversPage = homepage.clickHovers();
        var figureCaption = hoversPage.hoverOverFigure(1);
        assertTrue(figureCaption.isCaptionDisplayed(), "The caption is not displayed");
        assertEquals(figureCaption.getName(), "name: user1", "The name is incorrect");
        assertEquals(figureCaption.getLinkText(), "View profile", "The link text is incorrect");
        assertTrue(figureCaption.getLink().endsWith("/users/1"), "");
    }
}