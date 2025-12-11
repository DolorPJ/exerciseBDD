package com.example.steps;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.cucumber.java.en.*;

public class registerUser {
    @Then("user is redirect to the home page of title {string}")
    public void user_is_onHomePage(String expectedTitle) {

        WebDriver driver = CommonSteps.driver;  // IMPORTANT

        String actualTitle = driver.getTitle();
        System.out.println("Actual Title: " + actualTitle);

        Assert.assertEquals(actualTitle, expectedTitle, "Title is not matching");
        driver.quit();
    }
    
    @Given("user clicks on the Signin\\/Login button")
    public void user_clicks_on_the_signin_login_button() {
        WebDriver driver = CommonSteps.driver;
        driver.findElement(By.linkText("Signup / Login")).click();
        System.out.println("ser clicks on the Signin\\\\/Login button");
        
    }

    @Then("{string} text is visible")
    public void text_is_visible(String expectedText) {
        WebDriver driver = CommonSteps.driver;

        String actualText = driver.findElement(By.cssSelector(".signup-form h2")).getText();
        System.out.println("Actual Text = " + actualText);

        Assert.assertEquals(actualText, expectedText, "Text is not matched");
        System.out.println("text is visible");
        
        driver.quit();
    }
}

