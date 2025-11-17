package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By usernameField = By.xpath("//input[@name='username']");
    private By passwordField = By.xpath("//input[@name='password']");
    private By loginBtn = By.xpath("//input[@value='Log In']");
    private By errorMsg = By.xpath("//p[@class='error']");
    private By welcomeMsg = By.xpath("//h1[@class='title']");
    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    public void login(String username, String password) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginBtn).click();

    }

    public String actualMessage
            = driver.findElement(welcomeMsg).getText();

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }


}



