package com.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class accountInformationForm {

    private WebDriver driver;
    private WebDriverWait wait;

    // Title
    private By titleMr = By.id("id_gender1");
    private By titleMrs = By.id("id_gender2");

    // Account info
    private By passwordField = By.id("password");
    private By dayDropdown = By.id("days");
    private By monthDropdown = By.id("months");
    private By yearDropdown = By.id("years");
    private By newsletterCheckBox = By.id("newsletter");
    private By specialOfferCheckBox = By.id("optin");

    // Address
    private By inputFirstName = By.id("first_name");
    private By inputLastName = By.id("last_name");
    private By inputCompany = By.id("company");
    private By inputAddress1 = By.id("address1");
    private By inputAddress2 = By.id("address2");
    private By selectCountry = By.id("country");
    private By inputCity = By.id("city");
    private By inputState = By.id("state");
    private By inputZipcode = By.id("zipcode");
    private By inputMobileNumber = By.id("mobile_number");

    // Buttons / messages
    private By createAccountBtn = By.xpath("//button[@data-qa='create-account']");
    private By accountCreatedText = By.xpath("//h2[@data-qa='account-created']");
    private By continueBtn = By.xpath("//a[@data-qa='continue-button']");

    public accountInformationForm(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    private WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    private WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void selectTitle(String title) {
        if (title.equalsIgnoreCase("Mr")) waitClickable(titleMr).click();
        else if (title.equalsIgnoreCase("Mrs")) waitClickable(titleMrs).click();
    }

    public void enterPassword(String password) {
        WebElement e = waitClickable(passwordField);
        e.clear();
        e.sendKeys(password);
    }

    public void selectDay(String day) {
        new Select(waitVisible(dayDropdown)).selectByVisibleText(day);
    }

    public void selectMonth(String month) {
        new Select(waitVisible(monthDropdown)).selectByVisibleText(month);
    }

    public void selectYear(String year) {
        new Select(waitVisible(yearDropdown)).selectByVisibleText(year);
    }

    public void selectNewsletterCheckBox() {
        WebElement e = waitClickable(newsletterCheckBox);
        if (!e.isSelected()) e.click();
    }

    public void selectSpecialOfferCheckBox() {
        WebElement e = waitClickable(specialOfferCheckBox);
        if (!e.isSelected()) e.click();
    }

    public void enterFirstName(String v) { type(inputFirstName, v); }
    public void enterLastName(String v) { type(inputLastName, v); }
    public void enterCompany(String v) { type(inputCompany, v); }
    public void enterAddress1(String v) { type(inputAddress1, v); }
    public void enterAddress2(String v) { type(inputAddress2, v); }
    public void enterCity(String v) { type(inputCity, v); }
    public void enterState(String v) { type(inputState, v); }
    public void enterZipcode(String v) { type(inputZipcode, v); }
    public void enterMobile(String v) { type(inputMobileNumber, v); }

    public void selectCountry(String country) {
        new Select(waitVisible(selectCountry)).selectByVisibleText(country);
    }

    private void type(By locator, String value) {
        WebElement e = waitClickable(locator);
        e.clear();
        e.sendKeys(value);
    }

    public void clickCreateAccountButton() {
        waitClickable(createAccountBtn).click();
    }

    public String getAccountCreatedMessage() {
        return waitVisible(accountCreatedText).getText();
    }

    public void clickContinueButton() {
        waitClickable(continueBtn).click();
    }
}
