package com.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By signupLoginBtn = By.linkText("Signup / Login");
    private By deleteAccountBtn = By.linkText("Delete Account");
    private By loggedUserText = By.xpath("//li/a/b");
    private By accountDeletedText = By.xpath("//h2[@data-qa='account-deleted']");
    private By continueBtn = By.xpath("//a[@data-qa='continue-button']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginBtn)).click();
    }

    public String getLoggedUsername() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loggedUserText)).getText();
    }

    public void deleteAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteAccountBtn)).click();
    }

    public String getAccountDeletedMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountDeletedText)).getText();
    }

    public void clickContinueAfterDelete() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }
}
