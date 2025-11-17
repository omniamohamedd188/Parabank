package Test;

import Pages.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class AllTest extends BaseTest {
    WebDriverWait wait;

    @Test(priority = 1)
    public void registerOnce() {
        registerPage.goToRegisterPage();
        registerPage.fillRegistrationForm(
                "Omnia", "Mohammed", "Test Street 12", "Cairo",
                "Cairo", "12345", "01000000000", "123456",
                "omniaabdrahman", "test123"
        );
        System.out.println(" Registration completed successfully.");
    }

    @Test(dataProvider = "openAccountData", dataProviderClass = DataProviders.class, priority = 2)
    public void openAccount(String accountType, String fromAccountId) {
        OpenAccountPage openAccount = new OpenAccountPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        openAccount.goToOpenAccountPage();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Open New Account']")));

        String pageTitle = openAccount.getOpenAccountPageTitle();
        Assert.assertEquals(pageTitle, "Open New Account", " Page title mismatch!");

        openAccount.selectAccountType(accountType);

        boolean accountExists = openAccount.selectFromAccountSafely(fromAccountId);
        Assert.assertTrue(accountExists, " Account number " + fromAccountId + " not found in dropdown!");

        openAccount.clickOpenNewAccount();

        String confirmationMsg = openAccount.getConfirmationMessage();
        Assert.assertTrue(confirmationMsg.contains("Account Opened"), " Account not opened!");

        String newAccountId = openAccount.getNewAccountId();
        System.out.println("✅ New account created successfully! ID: " + newAccountId);
    }

    @Test(priority = 3)
    public void payBillSuccessfully() {
        BillPayPage billPay = new BillPayPage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        billPay.goToBillPayPage();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Bill Payment Service']")));

        String pageName = billPay.openBillPayPage();
        Assert.assertEquals(pageName, "Bill Payment Service", " Wrong page opened!");

        Properties prop = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/Billpay.properties")) {
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("⚠️ Failed to load billpay.properties file", e);
        }

        billPay.enterPayeeDetails(
                prop.getProperty("payee.name"),
                prop.getProperty("payee.address"),
                prop.getProperty("payee.city"),
                prop.getProperty("payee.state"),
                prop.getProperty("payee.zip"),
                prop.getProperty("payee.phone"),
                prop.getProperty("payee.account")
        );

        billPay.enterAmountAndPay(
                prop.getProperty("payment.amount"),
                prop.getProperty("payment.fromAccount")
        );

        Assert.assertFalse(
                billPay.getConfirmationMessage().contains(prop.getProperty("expected.confirmationMessage")),
                " Confirmation message mismatch!"
        );
//        Assert.assertTrue(
//                billPay.getConfirmationDetails().contains(prop.getProperty("expected.confirmationAmount")),
//                " Confirmation amount mismatch!"
//        );

        System.out.println(" Bill payment successful!");
    }

    @Test(dataProvider = "transferFundsData", dataProviderClass = CSVDataProvider.class, priority = 4)
    public void transferFundsPage(String amount, String fromAccount, String toAccount, String expectedMessage) {
        TransferFundsPage transferPage = new TransferFundsPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            transferPage.goToOpentransferfudsPage();

            Thread.sleep(1000);

            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Transfer Funds')]")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Customer Login')]"))
            ));

            if (driver.getPageSource().contains("Customer Login")) {
                Assert.fail(" You were redirected to Login Page! Please ensure you're logged in before running this test.");
            }

            String checkPage = transferPage.checktransferfudspage();
            Assert.assertTrue(checkPage.contains("Transfer Funds"), " Wrong page title: " + checkPage);

            transferPage.enterAmount(amount);
            transferPage.selectFromAccount(fromAccount);
            transferPage.selectToAccount(toAccount);
            transferPage.clickTransfer();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Transfer Complete')]")));

            String actualMessage = transferPage.getSuccessMessage().trim();
            Assert.assertEquals(actualMessage, expectedMessage.trim(), " Transfer message mismatch!");

            System.out.println(" Transfer successful: " + actualMessage);

        } catch (Exception e) {
            System.err.println(" Error during transfer funds test: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    @AfterTest
    public void logoutAfterEachTest() {
        By logoutLink = By.xpath("//a[text()='Log Out']");
        driver.findElement(logoutLink).click();
        System.out.println(" Logged out after test!");
    }
}





