package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    By product =
            By.linkText("MacBook");

    public boolean isProductDisplayed() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(product));

        return driver.findElement(product)
                .isDisplayed();
    }

    public void openProductPage() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(product))
                .click();
    }
}