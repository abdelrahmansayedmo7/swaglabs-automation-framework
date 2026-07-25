package testPage;

import Pages.AddToCartPage;
import Pages.LoginPage;
import Pages.ProductPage;
import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddToCart extends BaseTest {

//   // @Test
//    public void VisablitiyOfTheCartPage()
//    {
////        ProductPage productPage =new ProductPage( DriverSingleton.getDriverSingleton().getDriver());
//        LoginPage loginPage = new LoginPage(DriverSingleton.getDriverSingleton().getDriver());
//        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
//        AddToCartPage cartPage= productPage.ViewCart();
//       // cartPage.VisablityOfAddCartPage();
//        //softAssert.assertTrue(cartPage.VisablityOfAddCartPage());
//
//    }
    @Test
    public void ClickOnTheContinue() throws InterruptedException {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        AddToCartPage cartPage= productPage.ViewCart();
        Thread.sleep(2000);
      //  softAssert.assertTrue(cartPage.ClickOnContinueButton().ProductPageVisablity(),"Product page not displayed as expected");
    }
    @Test
    public void ClickOnTheCheckOut() throws InterruptedException {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        AddToCartPage cartPage= productPage.ViewCart();
        Thread.sleep(2000);
        cartPage.ClickOnCheckOut();
//        softAssert.assertTrue(,"Product page not displayed as expected");
    }
}
