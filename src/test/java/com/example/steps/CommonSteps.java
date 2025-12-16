package com.example.steps;

import com.example.base.Hooks;

import io.cucumber.java.en.Given;

public class CommonSteps {

    @Given("user opens the website {string}")
    public void user_opens_the_website(String url) {
        Hooks.driver.get(url);
    }
}
