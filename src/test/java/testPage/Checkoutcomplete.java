package testPage;

import Pages.*;
import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.testng.annotations.Test;

public class Checkoutcomplete extends BaseTest {

    @Test
    public void BackToHome() throws InterruptedException {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        AddToCartPage cartPage= productPage.ViewCart();
        Thread.sleep(2000);
        CheckOut check= cartPage.ClickOnCheckOut();
        CheckOutOverView CheckOutOverView = check.FillInformationAndContinue("Abdelrahman","Sayed","008");
//        CheckOutOverView.CheckoutCompleted();
        CheckOutComplete BackHome = CheckOutOverView.CheckoutCompleted();
        BackHome.CheckoutCompleted();
    }
}
