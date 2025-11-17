package Utils.java;


import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "openAccountData")
    public Object[][] provideOpenAccountData() {
        return new Object[][]{
                {"SAVINGS", "12345"},
                {"CHECKING", "67890"}

        };
    }
}
