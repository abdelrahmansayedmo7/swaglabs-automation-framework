package Reuse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FireFoxDriverClass extends WebDriverFactory{
    private static WebDriver driver;
    public static WebDriver getFireFoxDriver()
    {
        if(driver==null) {
            FirefoxOptions firefoxOptions =new FirefoxOptions();
            driver = new FirefoxDriver(firefoxOptions);
            driver.manage().window().maximize();
        }
        return driver;
    }
}
