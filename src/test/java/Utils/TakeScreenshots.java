package Utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class TakeScreenshots {
    private static final String screenshotDir = System.getProperty("user.dir")+ "/Screenshots";

    public void takeSnapShots(WebDriver driver, String screenShotName){
        //converting the driver to take a picture
       TakesScreenshot takeScreenshots = (TakesScreenshot)  driver;
        //Take the picture
        File src = takeScreenshots.getScreenshotAs(OutputType.FILE);
        //Save the picture on this directory
        File destination = new File(screenshotDir, screenShotName + ".jpeg");

        try{
            FileUtils.copyFile(src, destination);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
