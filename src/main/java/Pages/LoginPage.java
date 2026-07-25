package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    private final By userName = By.id("user-name");
    private final By pass =By.id("password");
    private final By loginButton =By.id("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void enterUsername(String username)
    {
        find(userName).sendKeys(username);
    }
    public WebElement getUserName(){

        return find(userName);
    }
    public WebElement getPassword(){

        return find(pass);
    }
    public WebElement getButton(){

        return find(loginButton);
    }
    public void enterPassword(String password)
    {
        find(pass).sendKeys(password);
    }
    public void clickOnloginButton()
    {
      find(loginButton).click();
    }
    public ProductPage LoginToTheWeb(String username, String password)
    {
        enterUsername(username);
        enterPassword(password);
        clickOnloginButton();
        return new ProductPage(driver);

    }
    public void clear()
    {
        find(userName).clear();
        find(pass).clear();
    }


}
