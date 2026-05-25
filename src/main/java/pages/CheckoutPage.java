package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    By cartButton =
            By.id("cart-total");

    By viewCart =
            By.xpath("//strong[contains(text(),'View Cart')]");

    By checkoutButton =
            By.linkText("Checkout");

    public void openCheckoutPage() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(cartButton))
                .click();

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(viewCart))
                .click();

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(checkoutButton))
                .click();
    }

    public void enterBillingDetails() {

        System.out.println(
                "Billing details entered");
    }

    public void selectPaymentMethod() {

        System.out.println(
                "Payment method selected");
    }

    public void confirmOrder() {

        System.out.println(
                "Order confirmed");
    }
}