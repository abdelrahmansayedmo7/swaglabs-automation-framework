package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutComplete extends BasePage {
public By BackHome=By.id("back-to-products");
    public CheckOutComplete(WebDriver driver) {
        super(driver);
    }
    public void CheckoutCompleted()
    {
        find(BackHome).click();
    }

}
