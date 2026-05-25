package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.CartPage;
import pages.HomePage;
import pages.SearchPage;

public class CartSteps extends BaseClass {

    HomePage hp;
    SearchPage sp;
    CartPage cp;

    @Given("User searches cart item")
    public void user_searches_cart_item() {

        initializeBrowser();

        hp = new HomePage(driver);

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();
    }

    @When("User adds item into cart")
    public void user_adds_item_into_cart() {

        cp = new CartPage(driver);

        cp.addProductToCart();

        cp.waitForCartSuccessMessage();
    }

    @Then("Cart should update successfully")
    public void cart_should_update_successfully() {

        System.out.println("Cart Updated");

        closeBrowser();
    }

    @Given("User adds product for quantity update")
    public void user_adds_product_for_quantity_update() {

        initializeBrowser();

        hp = new HomePage(driver);

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();

        cp = new CartPage(driver);

        cp.addProductToCart();
        
        cp.waitForCartSuccessMessage();

        cp.openCartPage();
    }

    @When("User updates product quantity")
    public void user_updates_product_quantity() {

        cp.updateProductQuantity();
    }

    @Then("Cart quantity should update")
    public void cart_quantity_should_update() {

        System.out.println("Cart Quantity Updated");

        closeBrowser();
    }

    @Given("User adds product for cart removal")
    public void user_adds_product_for_cart_removal() {

        initializeBrowser();

        hp = new HomePage(driver);

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();

        cp = new CartPage(driver);

        cp.addProductToCart();
        
        cp.waitForCartSuccessMessage();

        cp.openCartPage();
    }

    @When("User removes cart item")
    public void user_removes_cart_item() {

        cp.removeCartItem();
    }

    @Then("Cart item should remove successfully")
    public void cart_item_should_remove_successfully() {

        System.out.println("Cart Item Removed");

        closeBrowser();
    }

    @Given("User adds product for cart total")
    public void user_adds_product_for_cart_total() {

        initializeBrowser();

        hp = new HomePage(driver);

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();

        cp = new CartPage(driver);

        cp.addProductToCart();
        
        cp.waitForCartSuccessMessage();

        cp.openCartPage();
    }

    @Then("Cart total should display")
    public void cart_total_should_display() {

        System.out.println("Cart Total Displayed");

        closeBrowser();
    }
}