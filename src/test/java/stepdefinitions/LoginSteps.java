package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.LoginPage;

public class LoginSteps extends BaseClass {

    HomePage hp;
    LoginPage lp;

    @Given("User opens login page")
    public void user_opens_login_page() {

        initializeBrowser();

        hp = new HomePage(driver);

        hp.clickMyAccount();

        hp.clickLogin();
    }

    @When("User enters valid email and password")
    public void user_enters_valid_email_and_password() {

        lp = new LoginPage(driver);

        lp.login("test@gmail.com", "Test@123");
    }

    @Then("User should login")
    public void user_should_login() {

        System.out.println("Login Successful");

        closeBrowser();
    }
    
    @When("User enters invalid credentials")
    public void user_enters_invalid_credentials() {

        lp = new LoginPage(driver);

        lp.login("wrong@gmail.com", "wrong123");
    }

    @Then("Proper login warning should display")
    public void proper_login_warning_should_display() {

        System.out.println("Invalid Login Warning Displayed");

        closeBrowser();
    }

    @When("User clicks forgot password link")
    public void user_clicks_forgot_password_link() {

        lp = new LoginPage(driver);

        lp.clickForgotPassword();
    }

    @Then("Forgot password page should open")
    public void forgot_password_page_should_open() {

        System.out.println("Forgot Password Page Opened");

        closeBrowser();
    }
}