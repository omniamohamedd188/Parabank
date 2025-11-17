package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import Pages.RegisterPage;

public class BaseTest {

    protected WebDriver driver;
    protected RegisterPage registerPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        registerPage = new RegisterPage(driver);
    }

//    @AfterClass
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }

//
//    @BeforeMethod
//    public void loginBeforeEachTest() {
//        driver.get("https://parabank.parasoft.com/parabank/index.htm");
//        LoginPage loginPage = new LoginPage(driver);
//        loginPage.login("omniaUser", "VfDfrx4U!6V4G");
//    }


}


