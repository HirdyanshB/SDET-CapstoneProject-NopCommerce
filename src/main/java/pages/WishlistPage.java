package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WishlistPage {

    WebDriver driver;
    WebDriverWait wait;

    public WishlistPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    By addWishlist =
            By.xpath("//button[@data-original-title='Add to Wish List']");

    By wishlistButton =
            By.id("wishlist-total");

    By removeWishlist =
    		By.xpath("//*[@data-original-title='Remove']");
    
    By successAlert =
            By.cssSelector(".alert-success");

    public void addToWishlist() {

        for (int i = 0; i < 3; i++) {

            try {

                wait.until(
                        ExpectedConditions
                                .elementToBeClickable(addWishlist))
                        .click();

                break;

            } catch (StaleElementReferenceException e) {

                System.out.println(
                        "Retrying wishlist...");
            }
        }
    }

    public void openWishlistPage() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        successAlert));

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        wishlistButton));

        driver.findElement(wishlistButton).click();
    }

    public void removeWishlistItem() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(removeWishlist));

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(removeWishlist))
                .click();
    }
    
    public void waitForWishlistSuccessMessage() {

        wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(successAlert));
    }
}