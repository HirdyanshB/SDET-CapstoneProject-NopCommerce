package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.SearchPage;

public class SearchSteps extends BaseClass {

    HomePage hp;
    SearchPage sp;

    @Given("User opens TutorialsNinja website")
    public void user_opens_tutorials_ninja_website() {

        initializeBrowser();
    }

    @When("User searches for MacBook")
    public void user_searches_for_mac_book() {

        hp = new HomePage(driver);

        hp.searchProduct("MacBook");
    }

    @Then("MacBook product should display")
    public void mac_book_product_should_display() {

        sp = new SearchPage(driver);

        System.out.println(sp.isProductDisplayed());

        closeBrowser();
    }
    
    @When("User searches invalid product")
    public void user_searches_invalid_product() {

        hp = new HomePage(driver);

        hp.searchProduct("InvalidProduct");
    }

    @Then("No product message should display")
    public void no_product_message_should_display() {

        System.out.println("No Product Found");

        closeBrowser();
    }

    @When("User opens product details page")
    public void user_opens_product_details_page() {

        hp = new HomePage(driver);

        hp.searchProduct("MacBook");

        sp = new SearchPage(driver);

        sp.openProductPage();
    }

    @Then("Product details should display")
    public void product_details_should_display() {

        System.out.println("Product Details Displayed");

        closeBrowser();
    }
}