package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.WaitUtils;

import java.util.List;

public class CheckoutCompletePage {
    private WebDriver driver;
    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }
    private By successMessage = By.className("complete-header");
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");

    public boolean isOrderComplete(){
        return WaitUtils.waitForVisibility(driver, successMessage, 10).isDisplayed();
    }
    public void logout(){
        WaitUtils.waitForVisibility(driver, menuButton, 10).click();
        WaitUtils.waitForVisibility(driver, logoutLink, 10).click();
    }
}
