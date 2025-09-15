package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginFailTest extends BaseTest {

    @Test(dataProvider = "loginFailScenario", dataProviderClass = testdata.DataProviderClass.class)
    public void testFailLogin(String username, String password, String loggedInTextVerifier) {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getSuccessMessage(), loggedInTextVerifier);

    }
}
