package com.example.pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class SignupLogin {

    private WebDriver driver;
    private WebDriverWait wait;

    // -------- LOCATORS --------
    private By signupLoginText = By.xpath("//h2[text()='New User Signup!']");
    private By nameField = By.cssSelector("input[data-qa='signup-name']");
    private By emailField = By.cssSelector("input[data-qa='signup-email']");
    private By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private By accountInformationTitle = By.xpath("//h2[@class='title text-center']/b");

    // -------- CONSTRUCTOR --------
    public SignupLogin(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // -------- WAIT HELPERS --------
    private WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // -------- ACTIONS --------

    public String getSignupText() {
        return waitVisible(signupLoginText).getText();
    }

    public void enterName(String name) {
        WebElement e = waitVisible(nameField);
        e.clear();
        e.sendKeys(name);
    }

    public void enterEmail(String email) {
        WebElement e = waitVisible(emailField);
        e.clear();
        e.sendKeys(email);
    }

    public void clickSignupButton() {
        waitClickable(signupButton).click();
    }

    public String getAccountInformationTitle() {
        return waitVisible(accountInformationTitle).getText();
    }
}
