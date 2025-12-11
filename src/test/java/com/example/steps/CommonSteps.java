package com.example.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;

public class CommonSteps {

    public static WebDriver driver;

    @Given("user opens the website {string}")
    public void user_opens_the_website(String url) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }
}
