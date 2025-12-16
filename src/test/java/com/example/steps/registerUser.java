package com.example.steps;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.example.base.Hooks;
import com.example.pages.*;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;

public class registerUser {

    WebDriver driver = Hooks.driver;

    /* ---------------- HOME PAGE ---------------- */


    @Then("user is redirected to the home page with title {string}")
    public void user_is_redirected_to_home_page(String expectedTitle) {
        Assert.assertEquals(driver.getTitle(), expectedTitle);
    }

    @When("user clicks on the Signup\\/Login button")
    public void user_clicks_on_signup_login() {
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();
    }

    /* ---------------- SIGNUP / LOGIN PAGE ---------------- */

    @Then("{string} text is visible on Signin\\/Login page")
    public void signup_login_text_visible(String expectedText) {
        SignupLogin signup = new SignupLogin(driver);
        String actualText =  signup.getSignupText();
        Assert.assertEquals(actualText,expectedText,"title does not match");
    }

    @When("user enters name {string} and email {string}")
    public void user_enters_name_and_email(String name, String email) {
        SignupLogin signup = new SignupLogin(driver);
        signup.enterName(name);
        signup.enterEmail(email);
    }

    @When("user clicks on the Signup button")
    public void user_clicks_signup_button() {
        SignupLogin signup = new SignupLogin(driver);
        signup.clickSignupButton();
    }

    @Then("{string} text is visible on signup page")
    public void account_info_text_visible(String expectedText) {
        SignupLogin signup = new SignupLogin(driver);
        Assert.assertEquals(signup.getAccountInformationTitle(),expectedText, "text does not matched") ;
    }

    /* ---------------- ACCOUNT INFORMATION ---------------- */

    @When("user selects title {string}")
    public void user_selects_title(String title) {
        accountInformationForm form = new accountInformationForm(driver);
        form.selectTitle(title);
    }

    @And("user enters account information:")
    public void user_enters_account_information(DataTable table) {
        Map<String, String> data = table.asMap(String.class, String.class);
        accountInformationForm form = new accountInformationForm(driver);

        form.enterPassword(data.get("Password"));
        form.selectDay(data.get("Day"));
        form.selectMonth(data.get("Month"));
        form.selectYear(data.get("Year"));
    }

    @And("user selects the checkbox Sign up for our newsletter")
    public void user_selects_newsletter() {
        accountInformationForm form = new accountInformationForm(driver);
        form.selectNewsletterCheckBox();
    }

    @And("user selects the checkbox Receive special offers from our partners")
    public void user_selects_special_offer() {
        accountInformationForm form = new accountInformationForm(driver);
        form.selectSpecialOfferCheckBox();
    }

    /* ---------------- ADDRESS DETAILS ---------------- */

    @And("user enters address details:")
    public void user_enters_address_details(DataTable table) {
        Map<String, String> data = table.asMap(String.class, String.class);
        accountInformationForm form = new accountInformationForm(driver);

        form.enterFirstName(data.get("FirstName"));
        form.enterLastName(data.get("LastName"));
        form.enterCompany(data.get("Company"));
        form.enterAddress1(data.get("Address1"));
        form.enterAddress2(data.get("Address2"));
        form.selectCountry(data.get("Country"));
        form.enterCity(data.get("City"));
        form.enterState(data.get("State"));
        form.enterZipcode(data.get("Zipcode"));
        form.enterMobile(data.get("Mobile"));
    }

    /* ---------------- CREATE ACCOUNT ---------------- */

    @When("user clicks the Create Account button")
    public void user_clicks_create_account() {
        accountInformationForm form = new accountInformationForm(driver);
        form.clickCreateAccountButton();
    }

    @Then("{string} text is visible after clicking on Create Account button")
    public void account_created_message_visible(String expectedText) {
        accountInformationForm form = new accountInformationForm(driver);
        Assert.assertEquals(form.getAccountCreatedMessage(), expectedText);
    }

    @When("user clicks the Continue button after creating user")
    public void user_clicks_continue_after_create() {
        accountInformationForm form = new accountInformationForm(driver);
        form.clickContinueButton();
    }

    /* ---------------- LOGGED IN ---------------- */

    @Then("Logged in as {string} should be visible")
    public void logged_in_user_visible(String expectedName) {
        HomePage home = new HomePage(driver);
        Assert.assertEquals(home.getLoggedUsername(), expectedName);
    }

    /* ---------------- DELETE ACCOUNT ---------------- */

    @When("user clicks the Delete Account button")
    public void user_clicks_delete_account() {
        HomePage home = new HomePage(driver);
        home.deleteAccount();
    }

    @Then("{string} text is visible")
    public void account_deleted_message_visible(String expectedText) {
        HomePage home = new HomePage(driver);
        Assert.assertEquals(home.getAccountDeletedMessage(), expectedText);
    }

    @Then("user clicks the Continue button after deleting user")
    public void user_clicks_continue_after_delete() {
        HomePage home = new HomePage(driver);
        home.clickContinueAfterDelete();
    }
}
