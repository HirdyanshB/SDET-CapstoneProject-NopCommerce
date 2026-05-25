package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {

        this.driver = driver;
    }

    By firstName = By.id("input-firstname");
    By lastName = By.id("input-lastname");
    By email = By.id("input-email");
    By telephone = By.id("input-telephone");
    By password = By.id("input-password");
    By confirmPassword = By.id("input-confirm");
    By privacyPolicy = By.name("agree");
    By continueBtn = By.xpath("//input[@value='Continue']");
    By successMessage = By.xpath("//h1[contains(text(),'Your Account Has Been Created!')]");


    public void registerUser(String fname,
                             String lname,
                             String mail,
                             String phone,
                             String pwd) {

        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(telephone).sendKeys(phone);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(confirmPassword).sendKeys(pwd);

        driver.findElement(privacyPolicy).click();

        driver.findElement(continueBtn).click();
    }
    
    public void clickContinueButtonOnly() {

        driver.findElement(continueBtn).click();
    }
    
    public boolean isRegistrationSuccessful() {

        return driver.findElement(successMessage)
                .isDisplayed();
    }
}