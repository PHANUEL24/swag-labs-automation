package testdata;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"standard_user", "secret_sauce", "Products"}
        };
    }
    @DataProvider(name = "loginFailScenario")
    public Object[][] getDataFailScenario() {
        return new Object[][] {
                {"locked_out_user", "secret_sauce", "Products"}
        };
    }
}
