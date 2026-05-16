package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import base.BaseClass;

public class ScreenshotUtility 
{

    public static void captureScreenshot(String screenshotName)  throws IOException {

        TakesScreenshot ts =(TakesScreenshot) BaseClass.driver.get();

        File source = ts.getScreenshotAs(OutputType.FILE);

        File destination = new File("screenshots/" + screenshotName + ".png");

        FileUtils.copyFile(source, destination);

        System.out.println("Screenshot captured successfully");
    }
}