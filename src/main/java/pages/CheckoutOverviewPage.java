package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.WaitUtils;

import java.util.List;

public class CheckoutOverviewPage {
    private WebDriver driver;
    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    private By itemNames = By.className("inventory_item_name");
    private By itemPrices = By.className("inventory_item_price");
    private By totalPrice = By.className("summary_total_label");
    private By finishButton = By.id("finish");

    public boolean isItemInOverview(String name, double price) {
        List<WebElement> names = driver.findElements(itemNames);
        List < WebElement> prices = driver.findElements(itemPrices);
        for (int i = 0; i < names.size(); i++) {
            if(names.get(i).getText().equals(name) && Double.parseDouble(prices.get(i).getText().replace("$", "")) == price) {
                return true;
            }
        }
        return false;
    }
    public Double getTotalPrice() {
        String totalText = WaitUtils.waitForVisibility(driver, totalPrice, 10).getText();
        return Double.parseDouble(driver.findElement(totalPrice).getText().replace("Total: $", ""));
    }
    public void clickFinish() {
        WaitUtils.waitForVisibility(driver, finishButton, 10).click();
    }
}
