package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.SearchPage;

public class CheckoutSteps extends BaseClass {

    HomePage hp;
    SearchPage sp;
    CartPage cp;
    CheckoutPage cop;

    public void addProductForCheckout()
            throws InterruptedException {

        hp = new HomePage(driver);

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();

        cp = new CartPage(driver);

        cp.addProductToCart();
        
        cp.waitForCartSuccessMessage();
    }

    @Given("User adds product for checkout")
    public void user_adds_product_for_checkout()
            throws InterruptedException {

        initializeBrowser();

        addProductForCheckout();
    }

    @When("User proceeds to checkout page")
    public void user_proceeds_to_checkout_page() {

        cop = new CheckoutPage(driver);

        cop.openCheckoutPage();
    }

    @Then("Checkout page should display")
    public void checkout_page_should_display() {

        System.out.println("Checkout Page Displayed");

        closeBrowser();
    }

    @Given("User proceeds to checkout page directly")
    public void user_proceeds_to_checkout_page_directly()
            throws InterruptedException {

        initializeBrowser();

        addProductForCheckout();

        cop = new CheckoutPage(driver);

        cop.openCheckoutPage();
    }

    @When("User enters billing details")
    public void user_enters_billing_details() {

        cop.enterBillingDetails();
    }

    @Then("Billing details should save successfully")
    public void billing_details_should_save_successfully() {

        System.out.println("Billing Details Saved");

        closeBrowser();
    }

    @Given("User enters checkout billing details")
    public void user_enters_checkout_billing_details()
            throws InterruptedException {

        initializeBrowser();

        addProductForCheckout();

        cop = new CheckoutPage(driver);

        cop.openCheckoutPage();

        cop.enterBillingDetails();
    }

    @When("User selects payment method")
    public void user_selects_payment_method() {

        cop.selectPaymentMethod();
    }

    @Then("Payment method should select successfully")
    public void payment_method_should_select_successfully() {

        System.out.println("Payment Method Selected");

        closeBrowser();
    }

    @Given("User selects payment method in checkout")
    public void user_selects_payment_method_in_checkout()
            throws InterruptedException {

        initializeBrowser();

        addProductForCheckout();

        cop = new CheckoutPage(driver);

        cop.openCheckoutPage();

        cop.enterBillingDetails();

        cop.selectPaymentMethod();
    }

    @When("User confirms order")
    public void user_confirms_order() {

        cop.confirmOrder();
    }

    @Then("Order should confirm successfully")
    public void order_should_confirm_successfully() {

        System.out.println("Order Confirmed Successfully");

        closeBrowser();
    }
}