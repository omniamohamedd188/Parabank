package test.java;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import utils.BaseTest;
import utils.DataProviders;
import utils.CSVDataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AllTest extends test.java.BaseTest {

    @Test(dataProvider = "openAccountData", dataProviderClass = DataProviders.class, priority = 1)
    public void openAccount(String accountType, String fromAccountId) {
        OpenAccountPage openAccount = new OpenAccountPage(driver);

        openAccount.goToOpenAccountPage();

        String pageTitle = openAccount.getOpenAccountPageTitle();
        Assert.assertEquals(pageTitle, "Open New Account", "❌ Page title mismatch!");

        // Step 3: Select account type and from account
        openAccount.selectAccountType(accountType);
        openAccount.selectFromAccount(fromAccountId);
        String selectedAccount = openAccount.getSelectedFromAccount();
        System.out.println("🔹 Selected from account: " + selectedAccount);
        openAccount.clickOpenNewAccount();
        String confirmationMsg = openAccount.getConfirmationMessage();
        Assert.assertEquals(confirmationMsg, "Account Opened!", "❌ Account was not opened!");
        String newAccountId = openAccount.getNewAccountId();
        System.out.println("✅ New account created successfully! ID: " + newAccountId);
    }

    @Test(priority = 2)
    public void payBillSuccessfully() {
        BillPayPage billPay = new BillPayPage(driver);

        billPay.goToBillPayPage();
        String pageName = billPay.openBillPayPage();
        Assert.assertEquals(pageName, "Bill Payment Service", "❌ Wrong page opened!");

        // Step 2: Load test data
        Properties prop = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/billpay.properties")) {
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("⚠️ Failed to load billpay.properties file", e);
        }

        // Step 3: Fill Payee details
        billPay.enterPayeeDetails(
                prop.getProperty("payee.name"),
                prop.getProperty("payee.address"),
                prop.getProperty("payee.city"),
                prop.getProperty("payee.state"),
                prop.getProperty("payee.zip"),
                prop.getProperty("payee.phone"),
                prop.getProperty("payee.account")
        );

        // Step 4: Enter amount and pay
        billPay.enterAmountAndPay(
                prop.getProperty("payment.amount"),
                prop.getProperty("payment.fromAccount")
        );

        // Step 5: Validate confirmation
        Assert.assertTrue(
                billPay.getConfirmationMessage().contains(prop.getProperty("expected.confirmationMessage")),
                "❌ Confirmation message mismatch!"
        );
        Assert.assertTrue(
                billPay.getConfirmationDetails().contains(prop.getProperty("expected.confirmationAmount")),
                "❌ Confirmation amount mismatch!"
        );

        System.out.println("✅ Bill payment successful!");
    }

    @Test(dataProvider = "transferFundsData", dataProviderClass = CSVDataProvider.class, priority = 3)
    public void transferFundsPage(String amount, String fromAccount, String toAccount, String expectedMessage) {
        TransferFundsPage transferPage = new TransferFundsPage(driver);

        // Step 1: Navigate to Transfer Funds page
        transferPage.goToOpentransferfudsPage();

        // Step 2: Verify page title
        String checkPage = transferPage.checktransferfudspage();
        Assert.assertEquals(checkPage, "Transfer Funds", "❌ Wrong page title!");

        // Step 3: Perform transfer
        transferPage.enterAmount(amount);
        transferPage.selectFromAccount(fromAccount);
        transferPage.selectToAccount(toAccount);
        transferPage.clickTransfer();

        // Step 4: Validate success message
        String actualMessage = transferPage.getSuccessMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "❌ Transfer message mismatch!");

        System.out.println("✅ Transfer successful: " + actualMessage);
    }

    @AfterMethod
    public void logoutAfterEachTest() {
        By logoutLink = By.xpath("//a[text()='Log Out']");
        driver.findElement(logoutLink).click();
        System.out.println("🚪 Logged out after test!");
    }
}