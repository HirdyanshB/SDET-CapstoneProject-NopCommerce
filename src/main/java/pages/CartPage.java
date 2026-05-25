package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    By addToCart =
            By.id("button-cart");

    By cartButton =
            By.id("cart-total");

    By viewCart =
            By.xpath("//strong[contains(text(),'View Cart')]");

    By quantity =
            By.xpath("//input[contains(@name,'quantity')]");

    By update =
            By.xpath("//button[@data-original-title='Update']");

    By remove =
            By.xpath("//button[@data-original-title='Remove']");
    
    By successAlert =
            By.cssSelector(".alert-success");

    public void addProductToCart() {

        for (int i = 0; i < 3; i++) {

            try {

                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(addToCart))
                        .click();

                break;

            } catch (StaleElementReferenceException e) {

                System.out.println(
                        "Retrying add to cart...");
            }
        }
    }

    public void openCartPage() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartButton));

        WebElement cart =
                driver.findElement(cartButton);

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript("arguments[0].click();",
                cart);

        wait.until(
                ExpectedConditions.elementToBeClickable(viewCart));

        driver.findElement(viewCart).click();
    }
    
    public void updateProductQuantity() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(quantity));

        driver.findElement(quantity).clear();

        driver.findElement(quantity).sendKeys("2");

        driver.findElement(update).click();
    }

    public void removeCartItem() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(remove))
                .click();
    }
    
    public void waitForCartSuccessMessage() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(successAlert));
    }
}