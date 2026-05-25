package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public LogoutPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    By myAccount =
            By.xpath("//span[text()='My Account']");

    By logout =
            By.linkText("Logout");

    By logoutMessage =
            By.xpath("//h1[contains(text(),'Account Logout')]");

    public void logoutUser() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(myAccount))
                .click();

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(logout))
                .click();
    }

    public boolean isLogoutSuccessful() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(logoutMessage));

        return driver.findElement(logoutMessage)
                .isDisplayed();
    }
}