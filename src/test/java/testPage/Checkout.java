package testPage;

import Pages.AddToCartPage;
import Pages.CheckOut;
import Pages.LoginPage;
import Pages.ProductPage;
import Reuse.BaseTest;
import Reuse.DriverSingleton;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

public class Checkout extends BaseTest {

//    @Description("this test case is very imporatant")
//    @Severity(SeverityLevel.CRITICAL)
//    @Test
//    public void FillInfo() throws InterruptedException {
//        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
//        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
//        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
//        AddToCartPage cartPage= productPage.ViewCart();
//        Thread.sleep(2000);
//        CheckOut check= cartPage.ClickOnCheckOut();
//           check.FillInformationAndContinue("Abdelrahman", "Sayed", "009");
//           check.clearInfo();
//
//
//    }
    @Test
    public void CancelCheckout() throws InterruptedException {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(  DriverSingleton.getDriverSingleton().getDriver());
        ProductPage productPage=loginPage.LoginToTheWeb("standard_user","secret_sauce");
        AddToCartPage cartPage= productPage.ViewCart();
        Thread.sleep(2000);
        CheckOut check= cartPage.ClickOnCheckOut();
        check.CancleCheckOut();

    }
}
