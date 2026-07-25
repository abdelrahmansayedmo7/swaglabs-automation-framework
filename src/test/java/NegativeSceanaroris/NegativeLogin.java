package NegativeSceanaroris;

import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NegativeLogin  extends BaseTest{
    private WebElement userName;
    private WebElement password;
    private WebElement loginButton;
    private WebElement errorMessage;

    @Test
    public void inValidLogin( String username2 , String password2)
    {
         userName =  DriverSingleton.getDriverSingleton().getDriver().findElement(By.id("user-name"));
         password=  DriverSingleton.getDriverSingleton().getDriver().findElement(By.id("password"));
         loginButton=  DriverSingleton.getDriverSingleton().getDriver().findElement(By.id("login-button"));
//        errorMessage=driver.findElement(By.xpath("//h3[@data-test=\"error\"]"));
         userName.clear();
        userName.sendKeys(username2);
        password.clear();
        password.sendKeys(password2);
        loginButton.click();


    }

}
