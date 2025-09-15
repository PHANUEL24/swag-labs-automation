package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.WaitUtils;

import java.util.List;

public class CartPage {
    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    private By cartItems = By.className("cart_item");
    private By itemName = By.className("inventory_item_name");
    private By itemPrice = By.className("inventory_item_price");
    private By checkoutButton = By.id("checkout");

    public boolean isItemInCart(String name, double price) {
        List<WebElement> items = driver.findElements(cartItems);
        for (WebElement item: items) {
            String itemNameText = item.findElement(itemName).getText();
            Double itemPriceValue = Double.parseDouble(item.findElement(itemPrice).getText().replace("$", ""));
            if (itemNameText.equals(name) && itemPriceValue == price) {
                return true;
            }
        }
        return false;
    }
    public void clickCheckout() {
        WaitUtils.waitForVisibility(driver, checkoutButton, 10).click();

    }
}
