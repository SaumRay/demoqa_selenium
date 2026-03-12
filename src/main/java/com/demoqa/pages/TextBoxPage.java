package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TextBoxPage extends BasePage {

    private static final String PAGE_URL = "/text-box";

    @FindBy(id = "userName")
    private WebElement fullNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;

    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(id = "name")
    private WebElement outputName;

    @FindBy(id = "email")
    private WebElement outputEmail;

    @FindBy(css = "#currentAddress.mb-1")
    private WebElement outputCurrentAddress;

    @FindBy(css = "#permanentAddress.mb-1")
    private WebElement outputPermanentAddress;

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String baseUrl) {
        driver.get(baseUrl + PAGE_URL);
    }

    public void fillFullName(String name) {
        type(fullNameInput, name);
    }

    public void fillEmail(String email) {
        type(emailInput, email);
    }

    public void fillCurrentAddress(String address) {
        type(currentAddressInput, address);
    }

    public void fillPermanentAddress(String address) {
        type(permanentAddressInput, address);
    }

    public void clickSubmit() {
        scrollIntoView(submitButton);
        jsClick(submitButton);
    }

    public void fillAndSubmitForm(String name, String email, String currentAddr, String permanentAddr) {
        fillFullName(name);
        fillEmail(email);
        fillCurrentAddress(currentAddr);
        fillPermanentAddress(permanentAddr);
        clickSubmit();
    }

    public String getOutputName()             { return getText(outputName); }
    public String getOutputEmail()            { return getText(outputEmail); }
    public String getOutputCurrentAddress()   { return getText(outputCurrentAddress); }
    public String getOutputPermanentAddress() { return getText(outputPermanentAddress); }

    public boolean isOutputDisplayed() {
        return isDisplayed(outputName);
    }
}
