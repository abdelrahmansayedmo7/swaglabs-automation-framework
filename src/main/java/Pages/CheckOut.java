package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.security.PublicKey;

public class CheckOut extends BasePage {
    public By username = By.id("first-name");
    public By lastname=By.id("last-name");
    public By zipcode=By.id("postal-code");
    public By cancel=By.id("cancel");
    public By continue2 =By.id("continue");

    public CheckOut(WebDriver driver) {
        super(driver);
    }
    public CheckOutOverView FillInformationAndContinue(String userName, String lastName , String Code)
    {
        find(username).sendKeys(userName);
        find(lastname).sendKeys(lastName);
        find(zipcode).sendKeys(Code);
        find(continue2).click();
        return new CheckOutOverView(driver);
    }
    public AddToCartPage CancleCheckOut()
    {
        find(cancel).click();
        return new AddToCartPage(driver);
    }
    public void clearInfo()
    {
        find(username).clear();
        find(lastname).clear();
        find(zipcode).clear();
    }

}
