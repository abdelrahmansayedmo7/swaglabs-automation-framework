package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    public By productPage=By.xpath("//span[text()='Products']");
    public By product =By.id("add-to-cart-sauce-labs-backpack");
    public By SaucProduct=By.xpath("//div[text()='Sauce Labs Backpack']");
    public By CartIcon=By.xpath("//*[@id=\"shopping_cart_container\"]/a");
    public By LogoutButton=By.id("logout_sidebar_link");
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean ProductPageVisablity()
    {
        return find(productPage).isDisplayed();
    }
    public void addTheProductToCart()
    {
        find(product).click();
    }
    public void clickOnOneProduct(){
       find(SaucProduct).click();
    }
    public AddToCartPage ViewCart()
    {
        find(CartIcon).click();
        return new AddToCartPage(driver);
    }
    public void Logout(){
        find(LogoutButton).click();
    }


}
