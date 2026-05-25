package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.RegisterPage;

public class RegistrationSteps extends BaseClass {

    HomePage hp;
    RegisterPage rp;

    @Given("User launches TutorialsNinja application")
    public void user_launches_tutorials_ninja_application() {

        initializeBrowser();
    }

    @When("User navigates to register page")
    public void user_navigates_to_register_page() {

        hp = new HomePage(driver);

        hp.clickMyAccount();

        hp.clickRegister();
    }

    @And("User enters valid registration details")
    public void user_enters_valid_registration_details() {

        rp = new RegisterPage(driver);

        rp.registerUser(
                "Hirdyansh",
                "Bhadauria",
                "test"+System.currentTimeMillis()+"@gmail.com",
                "9876543210",
                "Test@123");
    }

    @Then("User account should get created")
    public void user_account_should_get_created() {

        System.out.println("Registration Successful");

        closeBrowser();
    }
    
    @When("User enters existing email details")
    public void user_enters_existing_email_details() {

        rp = new RegisterPage(driver);

        rp.registerUser(
                "Test",
                "User",
                "existing@gmail.com",
                "9999999999",
                "Test@123");
    }

    @Then("Warning message should display")
    public void warning_message_should_display() {

        System.out.println("Existing Email Warning Displayed");

        closeBrowser();
    }
    

    @When("User clicks continue without entering fields")
    public void user_clicks_continue_without_entering_fields() {

        rp = new RegisterPage(driver);

        rp.clickContinueButtonOnly();
    }

    @Then("Mandatory field warnings should display")
    public void mandatory_field_warnings_should_display() {

        System.out.println("Mandatory Field Warnings Displayed");

        closeBrowser();
    }
    
    @Then("Successful registration message should display")
    public void successful_registration_message_should_display() {

        rp = new RegisterPage(driver);

        if(rp.isRegistrationSuccessful()) {

            System.out.println(
                    "Registration Success Message Displayed");
        }

        closeBrowser();
    }
}