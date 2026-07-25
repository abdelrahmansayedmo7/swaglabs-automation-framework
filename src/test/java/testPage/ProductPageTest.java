package testPage;

import Pages.LoginPage;
import Pages.ProductPage;
import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseTest
{

    @Test
    public void VisablityOfTheProduct()  {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
      //  softAssert.assertTrue(productPage.ProductPageVisablity(),"Product page not displayed as expected");



    }
    @Test
    public void AddProductToCart()  {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        productPage.addTheProductToCart();

    }
    @Test
    public void ClickOnSaucProduct() {

        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        productPage.clickOnOneProduct();

    }

    @Test
    public void ViewCart()  {


        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        productPage.ViewCart();

    }

}
