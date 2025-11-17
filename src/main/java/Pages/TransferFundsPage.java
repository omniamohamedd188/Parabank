package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class TransferFundsPage {
    private WebDriver driver;
    private By transferfudspage = By.xpath("//a[text()='Transfer Funds']");
    private By confirmtransferfudspage = By.xpath("//*[text()='Transfer Funds']");
    private By amountField = By.id("amount");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By toAccountDropdown = By.id("toAccountId");
    private By transferButton = By.cssSelector("input[type='submit'][value='Transfer']");
    private By successMessage = By.xpath("//h1[contains(text(),'Transfer Complete!')]");

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToOpentransferfudsPage() {
        driver.findElement(transferfudspage).click();
    }

    public String checktransferfudspage() {
        return driver.findElement(confirmtransferfudspage).getText();
    }

    public void enterAmount(String amount) {
        driver.findElement(amountField).clear();
        driver.findElement(amountField).sendKeys(amount);
    }

    public void selectFromAccount(String accountNumber) {
        new Select(driver.findElement(fromAccountDropdown)).selectByVisibleText(accountNumber);
    }

    public void selectToAccount(String accountNumber) {
        new Select(driver.findElement(toAccountDropdown)).selectByVisibleText(accountNumber);
    }

    public void clickTransfer() {
        driver.findElement(transferButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}



