package Reuse;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

import java.io.File;
import java.io.IOException;

public class ScreenShots {
    public static File takeshots(WebDriver driver, String screenshotpath) throws IOException {
        TakesScreenshot scrshot =((TakesScreenshot)driver);
        File scrfile=scrshot.getScreenshotAs(OutputType.FILE);
        File DestFile = new File(screenshotpath);
        FileHandler.copy(scrfile,DestFile);
        return DestFile;

    }

}
