package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutOverView extends BasePage
{
public By cancel =By.id("cancel");
public By finish=By.id("finish");

   public CheckOutOverView(WebDriver driver) {
        super(driver);
    }
    public ProductPage CancleAndGoBackToProductpage()
{
    find(cancel).click();
    return new ProductPage(driver);
}
    public CheckOutComplete CheckoutCompleted()
    {
        find(finish).click();
        return new CheckOutComplete(driver);
    }
}
