package Reuse;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeDriverClass extends WebDriverFactory{
    public static WebDriver driver;
    public static WebDriver getEdgeDriver()
    {
        if(driver==null) {
            EdgeOptions edgeOptions =new EdgeOptions();
            driver = new EdgeDriver(edgeOptions);
            driver.manage().window().maximize();
        }
        return driver;
    }
}
