package fileupload;

import base.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FileUploadTests extends BaseTest {
    @Test
    public void testFileUpload() {
        String absoluteFilePath = "D:\\Automation\\Nezam\\selenuim\\resources\\aaaa.txt";
        var fileUploadPage = homepage.clickFileUpload();
        fileUploadPage.uploadFile(absoluteFilePath);
        assertEquals(fileUploadPage.getUploadedFileName(), "aaaa.txt", "The file name is incorrect");
    }

}
