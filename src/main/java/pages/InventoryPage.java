package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.WaitUtils;

import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }
    private By invertoryList = By.className("inventory_list");
    private By itemNames = By.className("inventory_item_name");
    private By itemPrices = By.className("inventory_item_price");
    private By addToCartButton = By.xpath("//button[contains(@id,'add-to-cart')]");
    private By cartIconNumber = By.cssSelector(".shopping_cart_badge");
    private By cartIcon = By.className("shopping_cart_link");

    public boolean isInventoryListDisplayed(){
       return WaitUtils.waitForVisibility(driver, invertoryList, 10).isDisplayed();
    }

    public String getItemName(int index){
        List<WebElement> items = driver.findElements(itemNames);
        return items.get(index).getText();
    }

    public double getItemPrice(int index){
        List<WebElement> items = driver.findElements(itemPrices);
        return Double.parseDouble(items.get(index).getText().replace("$", ""));
    }

    public void addItemToCart(int index){
        List<WebElement> buttons = driver.findElements(addToCartButton);
        buttons.get(index).click();
    }

    public int getCartCount(){
       return Integer.parseInt(WaitUtils.waitForVisibility(driver, cartIconNumber, 10).getText());
    }

    public void clickCartIcon(){
        WaitUtils.waitForVisibility(driver, cartIcon, 10).click();
    }
}
