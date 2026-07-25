package testPage;

import Pages.*;
import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.testng.annotations.Test;

public class CheckoutOverview extends BaseTest {

    @Test
    public void CancelCheckout() throws InterruptedException {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        AddToCartPage cartPage= productPage.ViewCart();
        Thread.sleep(2000);
        CheckOut check= cartPage.ClickOnCheckOut();
     CheckOutOverView CheckOutOverView = check.FillInformationAndContinue("firstName","Sayed","004");
     CheckOutOverView.CancleAndGoBackToProductpage();
    }
    @Test
    public void ClickOnFinish() throws InterruptedException {
        DriverSingleton.getDriverSingleton().getDriver().get(configHandler.getValue("url"));
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        AddToCartPage cartPage= productPage.ViewCart();
        Thread.sleep(2000);
        CheckOut check= cartPage.ClickOnCheckOut();
        CheckOutOverView CheckOutOverView = check.FillInformationAndContinue("Abdelrahman","Sayed","001");
        CheckOutOverView.CheckoutCompleted();
    }
}
