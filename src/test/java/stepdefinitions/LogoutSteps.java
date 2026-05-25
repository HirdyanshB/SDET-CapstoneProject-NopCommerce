package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.LoginPage;
import pages.LogoutPage;

public class LogoutSteps extends BaseClass {

    HomePage hp;
    LoginPage lp;
    LogoutPage lop;

    @Given("User logs into TutorialsNinja application")
    public void user_logs_into_tutorials_ninja_application() {

        initializeBrowser();

        hp = new HomePage(driver);

        hp.clickMyAccount();

        hp.clickLogin();

        lp = new LoginPage(driver);

        lp.login("hirdyanshbhadauria2908@gmail.com",
                 "Testing@123");
    }

    @When("User clicks logout button")
    public void user_clicks_logout_button() {

        lop = new LogoutPage(driver);

        lop.logoutUser();
    }

    @Then("User should logout successfully")
    public void user_should_logout_successfully() {

        System.out.println(
                "Logout Successful");
    }

    @And("Logout confirmation page should display")
    public void logout_confirmation_page_should_display() {

        if(lop.isLogoutSuccessful()) {

            System.out.println(
                    "Logout Confirmation Page Displayed");
        }

        closeBrowser();
    }
    
}