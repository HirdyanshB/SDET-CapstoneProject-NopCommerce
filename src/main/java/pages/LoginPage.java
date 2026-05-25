package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    By email = By.id("input-email");
    By password = By.id("input-password");
    By loginBtn =
            By.xpath("//input[@value='Login']");

    public void login(String mail, String pwd) {

        driver.findElement(email).sendKeys(mail);

        driver.findElement(password).sendKeys(pwd);

        driver.findElement(loginBtn).click();
    }
    
    By forgotPassword =
            By.linkText("Forgotten Password");

    public void clickForgotPassword() {

        driver.findElement(forgotPassword).click();
    }
}