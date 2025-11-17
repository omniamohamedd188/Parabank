package test.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import pages.LoginPage;
import pages.RegisterPage;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeSuite
    public void setup() {
        System.out.println("Runs before all test in this class");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        driver.get("https://parabank.parasoft.com");
        driver.manage().window().maximize();
        System.out.println("Website Opened Successfully!");
    }

    @BeforeSuite
    public void registerOnce() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.goToRegisterPage();
        registerPage.fillRegistrationForm(
                "Omnia", "Mohammed", "Street 123", "Cairo",
                "Egypt", "12345", "0101234567", "1111",
                "omniaUser", "VfDfrx4U!6V4G"
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement confirmationMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#rightPanel > p")));
        System.out.println("✅ Registration done once: " + confirmationMsg.getText());
    }

    @BeforeMethod
    public void loginBeforeEachTest() {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("omniaUser", "VfDfrx4U!6V4G");
    }


    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


}









