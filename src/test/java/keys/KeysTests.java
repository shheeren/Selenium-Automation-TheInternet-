package keys;

import base.BaseTest;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class KeysTests extends BaseTest {
    @Test
    public void testKeyPresses() {
        var keyPressesPage = homepage.clickKeyPresses(); // بترجع element من النوع KeyPressesPage ف لازم اعمل اوبجكت عشان دا اللي هأكسيز بيه الميثودز
        keyPressesPage.setText("A" + Keys.BACK_SPACE);

        assertEquals(keyPressesPage.getResultMessage(), "You entered: BACK_SPACE", "the text is incorrect");

    }

}
