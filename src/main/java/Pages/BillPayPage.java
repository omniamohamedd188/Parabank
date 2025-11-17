package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BillPayPage {

    private WebDriver driver;

    private By billPayLink = By.linkText("Bill Pay");
    private By billPaypage = By.xpath("//h1[text()='Bill Payment Service']");
    private By payeeName = By.name("payee.name");
    private By payeeAddress = By.name("payee.address.street");
    private By payeeCity = By.name("payee.address.city");
    private By payeeState = By.name("payee.address.state");
    private By payeeZip = By.name("payee.address.zipCode");
    private By payeePhone = By.name("payee.phoneNumber");
    private By payeeAccount = By.name("payee.accountNumber");
    private By verifyAccount = By.name("verifyAccount");
    private By amountField = By.name("amount");
    private By fromAccountDropdown = By.name("fromAccountId");
    private By sendPaymentBtn = By.cssSelector("input[value='Send Payment']");
    private By confirmationMsg = By.xpath("//div[@id='billpayResult']");
    private By confirmationDetails = By.cssSelector("#rightPanel > div > p");

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToBillPayPage() {
        driver.findElement(billPayLink).click();
    }

    public String openBillPayPage() {
        return driver.findElement(billPaypage).getText();
    }

    public void enterPayeeDetails(String name, String address, String city, String state,
                                  String zip, String phone, String account) {
        driver.findElement(payeeName).sendKeys(name);
        driver.findElement(payeeAddress).sendKeys(address);
        driver.findElement(payeeCity).sendKeys(city);
        driver.findElement(payeeState).sendKeys(state);
        driver.findElement(payeeZip).sendKeys(zip);
        driver.findElement(payeePhone).sendKeys(phone);
        driver.findElement(payeeAccount).sendKeys(account);
        driver.findElement(verifyAccount).sendKeys(account);
    }

    public void enterAmountAndPay(String amount, String fromAccount) {
        driver.findElement(amountField).sendKeys(amount);
        driver.findElement(fromAccountDropdown).sendKeys(fromAccount);
        driver.findElement(sendPaymentBtn).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMsg).getText();
    }

    public String getConfirmationDetails() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationDetails));
        return element.getText();
    }
}



