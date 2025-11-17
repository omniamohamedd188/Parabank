package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class OpenAccountPage {


    private WebDriver driver;

    private By openAccountLink = By.linkText("Open New Account");
    private By openAccountPageTitle = By.xpath("//h1[text()='Open New Account']");
    private By accountTypeDropdown = By.id("type");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By openNewAccountBtn = By.cssSelector("input[value='Open New Account']");
    private By confirmationMsg = By.xpath("//h1[text()='Account Opened!']");
    private By newAccountId = By.id("newAccountId");


    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
    }


    public void goToOpenAccountPage() {
        driver.findElement(openAccountLink).click();
    }

    public String getOpenAccountPageTitle() {
        return driver.findElement(openAccountPageTitle).getText();
    }

    public void selectAccountType(String type) {
        new Select(driver.findElement(accountTypeDropdown)).selectByVisibleText(type);
    }

    public void selectFromAccount(String accountNumber) {
        WebElement dropdown = driver.findElement(fromAccountDropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(accountNumber);
    }

    public String getSelectedFromAccount() {
        WebElement dropdown = driver.findElement(fromAccountDropdown);
        Select select = new Select(dropdown);
        return select.getFirstSelectedOption().getText();
    }

    public void clickOpenNewAccount() {
        driver.findElement(openNewAccountBtn).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMsg).getText();
    }

    public String getNewAccountId() {
        return driver.findElement(newAccountId).getText();
    }

    public boolean selectFromAccountSafely(String accountNumber) {
        WebElement dropdown = driver.findElement(By.id("fromAccountId"));
        Select select = new Select(dropdown);
        List<WebElement> options = select.getOptions();

        for (WebElement option : options) {
            if (option.getText().trim().equals(accountNumber)) {
                select.selectByVisibleText(accountNumber);
                return true;
            }
        }

        System.out.println("⚠️ Account " + accountNumber + " not found in dropdown.");
        return false;
    }
    }

