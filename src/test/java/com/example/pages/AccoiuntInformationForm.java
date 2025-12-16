package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccoiuntInformationForm {
	private WebDriver driver;
	private WebDriverWait wait;
	By titleMr = By.id("id_gender1");
	By titleMrs = By.id("id_gender2");
	By InputName = By.id("name");
	By InputEmail = By.id("email");
	By InputPassword = By.id("password");
	By dateDropdown = By.id("days");
	By monthDropdown = By.id("uniform-months");
	By yearDropdown = By.id("uniform-years");
	By NewsLaterCheckBox = By.id("newsletter");
	By SpecialOfferCheckBox = By.id("uniform-optin");
	
	//Address Information
	By inputFirstName = By.id("first_name");
	By inputLastName = By.id("last_name");
	By inputcompany = By.id("company");
	By inputAddress1 = By.id("address1");
	By inputAddress2 = By.id("address2");
	By selectCountry = By.id("country");
	By inputState = By.id("state");
	By inputZipcode = By.id("zipcode");
	By inputMobileNumber = By.id("mobile_number");
	// Create Account button
	By createAccountBtn = By.xpath("//button[@data-qa='create-account']");
	By textAccountCreated = By.xpath("//h2[@data-qa=\'account-created\']");
	By BtnCountinue = By.xpath("//a[data-qa=\'continue-button\']");
	
	
	
	
	
	public AccoiuntInformationForm (WebDriver driver) {
		this.driver = driver;
	}
	
	private WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
	
	public void selectTitle(String title) {
        if (title.equalsIgnoreCase("Mr")) {
            driver.findElement(titleMr).click();
        } else if (title.equalsIgnoreCase("Mrs")) {
            driver.findElement(titleMrs).click();
        }
    }
///////////////////////////-------------------///////////////////
	
	public void EnterName(String name) {
		WebElement element = waitForElement(InputName);
		element.clear();
		element.sendKeys(name);
	}
	
	public void EnterEmail(String email) {
		WebElement element = waitForElement(InputEmail);
		element.clear();
		element.sendKeys(email);
	}
	public void EnterPassword(String password) {
		WebElement element = waitForElement(InputPassword);
		element.clear();
		element.sendKeys(password);
	}
	public void SelectDay(String day) {
		Select select = new Select(waitForElement(dateDropdown));
		select.deselectAll();
		select.selectByVisibleText(day);
	}
	public void selectMonth(String Month) {
		Select select = new Select(waitForElement(monthDropdown));
		select.deselectAll();
		select.selectByVisibleText(Month);
	}
	public void selectYear(String Year) {
		Select select = new Select(waitForElement(yearDropdown));
		select.deselectAll();
		select.selectByVisibleText(Year);
	}
	public void selectNewsLaterCheckBox() {
		driver.findElement(NewsLaterCheckBox).click();		
	}
	
	public void selectSpecialOfferCheckBox() {
		driver.findElement(SpecialOfferCheckBox);
	}
	
///////////////---------------------/////////////////////////
	public void eneterFirstName(String firstName) {
		WebElement element = waitForElement(inputFirstName);
		element.clear();
		element.sendKeys(firstName);
	}
	public void eneterLaststName(String lastName) {
		WebElement element = waitForElement(inputLastName);
		element.clear();
		element.sendKeys(lastName);
	}
	public void enterCompanyName(String Company) {
		WebElement element = waitForElement(inputcompany);
		element.clear();
		element.sendKeys(Company);
	}
	public void eneterAddress1(String address1) {
		WebElement element = waitForElement(inputAddress1);
		element.clear();
		element.sendKeys(address1);
	}
	public void eneterAddress2(String address2) {
		WebElement element = waitForElement(inputAddress2);
		element.clear();
		element.sendKeys(address2);
	}
	public void eneterState(String state) {
		WebElement element = waitForElement(inputState);
		element.clear();
		element.sendKeys(state);
	}
	
	public void selectContry(String country) {
		Select select = new Select(waitForElement(selectCountry));
		select.deselectAll();
		select.selectByVisibleText(country);
	}
	public void eneterZipcode(String zipcode) {
		WebElement element = waitForElement(inputZipcode);
		element.clear();
		element.sendKeys(zipcode);
	}
	public void enterMobileNumber(String number) {
		WebElement element = waitForElement(inputMobileNumber);
		element.clear();
		element.sendKeys(number);
	}
	public void clickCreateAccountButton() {
		WebElement element = waitForElement(createAccountBtn);
		element.click();
	}
	public String getAccountCreatedMessage() {
	    return wait
	            .until(ExpectedConditions.visibilityOfElementLocated(textAccountCreated))
	            .getText();
	}
	public void btnCountinueClick() {
		WebElement element = waitForElement(BtnCountinue);
		element.click();
	}
	
}
