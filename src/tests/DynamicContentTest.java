package tests;

import base.BaseTest;
import org.openqa.selenium.*;
import org.testng.annotations.Test;
import pages.HomePage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class DynamicContentTest extends BaseTest {

    @Test
    public void dynamicContentScreenshots() throws Exception {
        HomePage home = new HomePage(driver);

        takeShot("screens/before.png");

        home.goToLaptops();
        Thread.sleep(1500);

        takeShot("screens/after.png");
    }

    public void takeShot(String path) throws Exception {
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File dst = new File(path);
        dst.getParentFile().mkdirs();
        Files.copy(src.toPath(), dst.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }
}
