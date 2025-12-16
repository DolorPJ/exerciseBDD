package com.example.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/feature",
    glue = {"com.example.steps"},
    plugin = {"pretty", "html:target/cucumber-reports.html"},
    monochrome = true,
    dryRun = true

)
public class TestRunner extends AbstractTestNGCucumberTests {
}
