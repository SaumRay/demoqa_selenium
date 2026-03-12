package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RadioButtonPage extends BasePage {

    private static final String PAGE_URL = "/radio-button";

    @FindBy(css = "label[for='yesRadio']")
    private WebElement yesRadioLabel;

    @FindBy(css = "label[for='impressiveRadio']")
    private WebElement impressiveRadioLabel;

    @FindBy(css = "label[for='noRadio']")
    private WebElement noRadioLabel;

    @FindBy(css = ".mt-3 span.text-success")
    private WebElement successText;

    public RadioButtonPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String baseUrl) {
        driver.get(baseUrl + PAGE_URL);
    }

    public void selectYes() {
        click(yesRadioLabel);
    }

    public void selectImpressive() {
        click(impressiveRadioLabel);
    }

    public void selectNo() {
        // 'No' is disabled on DemoQA, kept for completeness
        click(noRadioLabel);
    }

    public boolean isNoRadioDisabled() {
        try {
            WebElement noRadio = driver.findElement(org.openqa.selenium.By.id("noRadio"));
            return !noRadio.isEnabled();
        } catch (Exception e) {
            return true;
        }
    }

    public String getSuccessMessage() {
        return getText(successText);
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successText);
    }
}
