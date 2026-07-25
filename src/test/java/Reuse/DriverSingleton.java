package Reuse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSingleton {
    private static WebDriver driver;
    private static DriverSingleton ds=null;
    private DriverSingleton(){
      setDriver();
    }
    public static DriverSingleton getDriverSingleton()
    {
        if(ds==null)
        {
            ds=new DriverSingleton();

        }
        return ds;
    }
    private void setDriver()
    {
        ChromeOptions chromeOptions=new ChromeOptions();
        chromeOptions.addArguments("--Incognito");
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
    }

    public  WebDriver getDriver() {
        return driver;
    }


}
