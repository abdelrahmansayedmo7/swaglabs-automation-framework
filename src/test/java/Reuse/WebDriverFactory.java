package Reuse;

import org.openqa.selenium.WebDriver;

public class WebDriverFactory {
   private static WebDriver driver=null;
   public static WebDriver getDriver(String borwser)
   {
       switch (borwser.toLowerCase())
       {
           case "chrome":
               driver= ChromeDriverClass.getChromeDriver();
               break;
           case "firefox":
               driver=FireFoxDriverClass.getFireFoxDriver();
               break;
           case "edge":
               driver = EdgeDriverClass.getEdgeDriver();
               break;


       }
       return driver;
   }
}
