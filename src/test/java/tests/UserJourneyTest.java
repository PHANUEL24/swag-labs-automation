package tests;

import base.BaseTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class UserJourneyTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = testdata.DataProviderClass.class)
    public void shopingTest(String username, String password, String loggedInTextVerifier) {
        LoginPage loginPage = new LoginPage(driver);
        org.testng.Assert.assertTrue(loginPage.isLoginButtonDisplayed());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        org.testng.Assert.assertEquals(loginPage.getSuccessMessage(), loggedInTextVerifier);

        //Inventory Page
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isInventoryListDisplayed());
        String firstItemName = inventoryPage.getItemName(0);
        double firstItemPrice = inventoryPage.getItemPrice(0);
        String secondItemName = inventoryPage.getItemName(1);
        double secondItemPrice = inventoryPage.getItemPrice(1);
        inventoryPage.addItemToCart(0);
        inventoryPage.addItemToCart(0);
        Assert.assertEquals(inventoryPage.getCartCount(), 2);
        inventoryPage.clickCartIcon();

        //Cart Page
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isItemInCart(firstItemName, firstItemPrice));
        Assert.assertTrue(cartPage.isItemInCart(secondItemName, secondItemPrice));
        cartPage.clickCheckout();

        //Checkout info
        CheckoutInfoPage checkoutInfoPage = new CheckoutInfoPage(driver);
        checkoutInfoPage.enterCheckoutInfo("John", "Doe", "12345");
        checkoutInfoPage.clickContinue();

        //Checkout Overview
        CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
        Assert.assertTrue(checkoutOverviewPage.isItemInOverview(firstItemName,firstItemPrice));
        Assert.assertTrue(checkoutOverviewPage.isItemInOverview(secondItemName,secondItemPrice));
        double expectedTotal = firstItemPrice + secondItemPrice;
        Assert.assertTrue(checkoutOverviewPage.getTotalPrice()>=expectedTotal);
        checkoutOverviewPage.clickFinish();

        //Checkout Complete
        CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(driver);
        Assert.assertTrue(checkoutCompletePage.isOrderComplete());
        checkoutCompletePage.logout();

        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
    }
}
