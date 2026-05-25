package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    By myAccount =
            By.xpath("//span[text()='My Account']");

    By register =
            By.linkText("Register");

    By login =
            By.linkText("Login");

    By searchBox =
            By.name("search");

    By searchButton =
            By.xpath("//button[contains(@class,'btn-default')]");

    public void clickMyAccount() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(myAccount))
                .click();
    }

    public void clickRegister() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(register))
                .click();
    }

    public void clickLogin() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(login))
                .click();
    }

    public void searchProduct(String product) {

        for (int i = 0; i < 3; i++) {

            try {

                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(searchBox));

                driver.findElement(searchBox).clear();

                driver.findElement(searchBox)
                        .sendKeys(product);

                driver.findElement(searchButton)
                        .click();

                break;

            } catch (StaleElementReferenceException e) {

                System.out.println(
                        "Retrying search...");
            }
        }
    }
}