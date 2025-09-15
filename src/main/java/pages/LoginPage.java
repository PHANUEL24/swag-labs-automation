package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.WaitUtils;

public class LoginPage {
    private WebDriver driver;
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By loggedInMessage = By.className("title");
    //.login_logo

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void enterUsername(String username){
        WaitUtils.waitForVisibility(driver, usernameField, 10).sendKeys(username);
    }
    public void enterPassword(String password){
        WaitUtils.waitForVisibility(driver, passwordField, 10).sendKeys(password);
    }
    public void clickLogin(){
        WaitUtils.waitForVisibility(driver, loginButton, 10).click();
    }

    public String getSuccessMessage(){
        return WaitUtils.waitForVisibility(driver, loggedInMessage, 10).getText();
    }

    public boolean isLoginButtonDisplayed(){
        return WaitUtils.waitForVisibility(driver, loginButton, 10).isDisplayed();
    }

}
