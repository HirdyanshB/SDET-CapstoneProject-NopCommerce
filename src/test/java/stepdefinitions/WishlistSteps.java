package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.LoginPage;
import pages.SearchPage;
import pages.WishlistPage;

public class WishlistSteps extends BaseClass {

    HomePage hp;
    LoginPage lp;
    WishlistPage wp;
    SearchPage sp;

    public void loginApplication() {

        hp = new HomePage(driver);

        hp.clickMyAccount();

        hp.clickLogin();

        lp = new LoginPage(driver);

        lp.login("hirdyanshbhadauria2908@gmail.com", "Testing@123");
    }

    @Given("User logs into TutorialsNinja")
    public void user_logs_into_tutorials_ninja() {

        initializeBrowser();

        loginApplication();
    }

    @When("User searches and adds product to wishlist")
    public void user_searches_and_adds_product_to_wishlist() {

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();

        wp = new WishlistPage(driver);

        wp.addToWishlist();

        wp.waitForWishlistSuccessMessage();
    }
    
    @Then("Wishlist should get updated")
    public void wishlist_should_get_updated() {

        System.out.println("Wishlist Updated");

        closeBrowser();
    }

    @Given("User already added product into wishlist")
    public void user_already_added_product_into_wishlist() {

        initializeBrowser();

        loginApplication();

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();

        wp = new WishlistPage(driver);

        wp.addToWishlist();

        wp.waitForWishlistSuccessMessage();

        wp.openWishlistPage();
    }

    @When("User removes wishlist product")
    public void user_removes_wishlist_product() {

        wp.removeWishlistItem();
    }

    @Then("Wishlist should remove item successfully")
    public void wishlist_should_remove_item_successfully() {

        System.out.println("Wishlist Removed");

        closeBrowser();
    }

    @Given("User opens wishlist page after login")
    public void user_opens_wishlist_page_after_login() {

        initializeBrowser();

        loginApplication();

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();

        wp = new WishlistPage(driver);

        wp.addToWishlist();

        wp.waitForWishlistSuccessMessage();

        wp.openWishlistPage();
    }
    
    @Then("Wishlist page should display")
    public void wishlist_page_should_display() {

        System.out.println("Wishlist Page Displayed");

        closeBrowser();
    }
}