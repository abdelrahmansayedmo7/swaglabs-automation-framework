package testPage;

import Pages.LoginPage;
import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private Logger log = LogManager.getLogger(LoginTest.class);
    @Test
    public void openBrowser() throws InterruptedException {
        // This will now work because driver is no longer null
        DriverSingleton.getDriverSingleton().getDriver().get(configHandler.getValue("url"));
       // driver.get(configHandler.getValue("url"));
//        softAssert.assertTrue(loginPage.getUserName().isDisplayed(),"the user name is not displayed");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.LoginToTheWeb(configHandler.getValue("username"),configHandler.getValue("password"));
//        softAssert.assertAll();


//        WebElement password= driver.findElement(By.id("password"));
//        WebElement username=driver.findElement(By.id("user-name"));
//        WebElement loginButton =driver.findElement(By.id("login-button"));
//        username.sendKeys("standard_user");
//        password.sendKeys("secret_sauce");
//        loginButton.click();
//        wait.until((ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"header_container\"]/div[2]/span"))));
//        WebElement product=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span"));
//        Assert.assertTrue(product.isDisplayed(),"products does not shown correctly");
//        WebElement addToCart= driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
//        WebElement shoppingCart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
//        addToCart.click();
//        shoppingCart.click();
//        WebElement NameofTheItem=driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div"));
//        Assert.assertTrue(NameofTheItem.isDisplayed(),"The item did not added to the cart");
//        WebElement Checkout=driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
//        Checkout.click();
//        WebElement firstName=driver.findElement(By.xpath("//*[@id=\"first-name\"]"));
//        WebElement lastName=driver.findElement(By.xpath("//*[@id=\"last-name\"]"));
//        WebElement ZipCode=driver.findElement(By.xpath("//*[@id=\"postal-code\"]"));
//        WebElement continueButton=driver.findElement(By.xpath("//*[@id=\"continue\"]"));
//        firstName.sendKeys("mohamed");
//        lastName.sendKeys("emad");
//        ZipCode.sendKeys("0000");
//        continueButton.click();
//        WebElement finishButton =driver.findElement(By.xpath("//*[@id=\"finish\"]"));
//        finishButton.click();
    }
//    @Test(dataProvider = "loginData",dataProviderClass = TestData.class)
//    public void NegativeLogin(String username1 , String password1)
//    {
//        //valid user name with wrong password
//        login.inValidLogin(username1,password1);
//    }
}
