package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage extends BasePage {
    public By CartTitle=By.xpath("//span[text()='Your Cart']");
    public By ContinueButton=By.id("continue-shopping");
    public  By Checkout=By.id("checkout");
    public AddToCartPage(WebDriver driver) {
        super(driver);
    }
   // public boolean VisablityOfAddCartPage()
  //  {
     //   return find(CartTitle).isDisplayed();
    //}
    public ProductPage ClickOnContinueButton()
    {
         find(ContinueButton).click();
         return new ProductPage(driver);
    }
    public CheckOut ClickOnCheckOut()
    {
        find(Checkout).click();
        return new CheckOut(driver);
    }

}
