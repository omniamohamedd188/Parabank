package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

        private WebDriver driver;

        private By registerlink = By.linkText("Register");
        private By firstName = By.id("customer.firstName");
        private By lastName = By.id("customer.lastName");
        private By address = By.id("customer.address.street");
        private By city = By.id("customer.address.city");
        private By state = By.id("customer.address.state");
        private By zipCode = By.id("customer.address.zipCode");
        private By phone = By.id("customer.phoneNumber");
        private By ssn = By.id("customer.ssn");
        private By username = By.id("customer.username");
        private By password = By.id("customer.password");
        private By confirmPassword = By.id("repeatedPassword");
        private By registerBtn = By.xpath("//input[@value='Register']");


        public RegisterPage(WebDriver driver) {
            this.driver = driver;
        }

        public void goToRegisterPage() {

            driver.findElement(registerlink).click();
        }

        public void fillRegistrationForm(String fN, String lN, String addr, String cty,
                                         String st, String zip, String ph, String ssnVal,
                                         String user, String pass) {
            driver.findElement(firstName).sendKeys(fN);
            driver.findElement(lastName).sendKeys(lN);
            driver.findElement(address).sendKeys(addr);
            driver.findElement(city).sendKeys(cty);
            driver.findElement(state).sendKeys(st);
            driver.findElement(zipCode).sendKeys(zip);
            driver.findElement(phone).sendKeys(ph);
            driver.findElement(ssn).sendKeys(ssnVal);
            driver.findElement(username).sendKeys(user);
            driver.findElement(password).sendKeys(pass);
            driver.findElement(confirmPassword).sendKeys(pass);
            driver.findElement(registerBtn).click();
        }

    }

