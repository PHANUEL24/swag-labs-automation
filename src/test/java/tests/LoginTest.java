package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utilities.DriverFactory;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = testdata.DataProviderClass.class)
    public void testLogin(String username, String password, String loggedInTextVerifier) {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getSuccessMessage(), loggedInTextVerifier);

    }

}
