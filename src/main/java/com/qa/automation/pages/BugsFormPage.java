package com.qa.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BugsFormPage extends BasePage {

    @FindBy(id = "firstName")
    private WebElement firstNameInput;

    @FindBy(id = "lastName")
    private WebElement lastNameInput;

    @FindBy(id = "phone")
    private WebElement phoneInput;

    @FindBy(id = "countries_dropdown_menu")
    private WebElement countryDropdown;

    @FindBy(id = "emailAddress")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "exampleCheck1")
    private WebElement termsCheckbox;

    @FindBy(id = "registerBtn")
    private WebElement registerButton;

    @FindBy(id = "message")
    private WebElement successMessage;

    public BugsFormPage(WebDriver driver) {
        super(driver);
    }

    public BugsFormPage enterFirstName(String firstName) {
        type(firstNameInput, firstName);
        return this;
    }

    public BugsFormPage enterLastName(String lastName) {
        type(lastNameInput, lastName);
        return this;
    }

    public BugsFormPage enterPhone(String phone) {
        type(phoneInput, phone);
        return this;
    }

    public BugsFormPage selectCountry(String countryVisibleText) {
        selectByVisibleText(countryDropdown, countryVisibleText);
        return this;
    }

    public BugsFormPage enterEmail(String email) {
        type(emailInput, email);
        return this;
    }

    public BugsFormPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public BugsFormPage acceptTerms(boolean shouldAccept) {
        scrollIntoView(termsCheckbox);
        enableElement(termsCheckbox);
        setCheckboxState(termsCheckbox, shouldAccept);
        return this;
    }

    public BugsFormPage submit() {
        scrollIntoView(registerButton);
        click(registerButton);
        return this;
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public boolean isSuccessMessageDisplayed() {
        return waitForVisibility(successMessage).isDisplayed();
    }
}
