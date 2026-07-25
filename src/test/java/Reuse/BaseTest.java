package Reuse;

//import NegativeSceanaroris.NegativeLogin;
//import Pages.LoginPage;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
//import testPage.LoginTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class BaseTest {
    public WebDriverWait wait;
     public SoftAssert softAssert;
     private String username="user-name";
     private String password="secret_sauce";
    String WrongPassword="1234";
    public JsonFileManager jsonFileManager;
    public ConfigHandler configHandler;
  public ArrayList<String> firstName;
    public ArrayList<String> LastName;;
  public  String code;
   // public   NegativeLogin login;
   private Logger log= LogManager.getLogger(BaseTest.class);
 public  WebDriver driver;

    // Global variable
//    public static WebDriver driver;
    @BeforeTest
    public void setUp(){
 //  DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        jsonFileManager =new JsonFileManager("src/main/resources/data.json");
        log.debug("Json file manage initialize");
//        DriverSingleton.getDriverSingleton();
        log.debug("config handler initialized");
        configHandler =new ConfigHandler("src/main/resources/conig.properties");
        firstName= (ArrayList<String>) jsonFileManager.getValue("firstName");
        LastName= (ArrayList<String>) jsonFileManager.getValue("lastName");
        code=(String) jsonFileManager.getValue("postalCode");
        driver =WebDriverFactory.getDriver(configHandler.getValue("browser"));

        // Remove 'WebDriver' from the front to use the global variable


      softAssert =new SoftAssert();

    }
    @BeforeMethod
    public void Before()  {

        configHandler=new ConfigHandler("src/main/resources/conig.properties");
        log.info("Driver clolsed");


    }

@AfterMethod
    public void After()
{
//    softAssert.assertAll();
    log.info("Driver closed");
    try{
        Allure.addAttachment("log file",new FileInputStream("logs/application.log"));
    }
    catch (Exception e)
    {
        e.printStackTrace();

    }

}
    @AfterMethod
    public void checkFail(ITestResult result) throws IOException {
        if(result.getStatus()==2)
        {
         File srcShoot= ScreenShots.takeshots(DriverSingleton.getDriverSingleton().getDriver(),"screenshots/"+result.getName()+".png");
         Allure.addAttachment("Screenshot",new FileInputStream(srcShoot));

        }

    }

//    @AfterTest
//    public void tearDown()
//    {
//        DriverSingleton.getDriverSingleton().getDriver().quit();
//    }
}