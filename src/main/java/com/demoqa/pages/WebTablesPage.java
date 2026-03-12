package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class WebTablesPage extends BasePage {

    private static final String PAGE_URL = "/webtables";

    @FindBy(id = "addNewRecordButton")
    private WebElement addNewRecordButton;

    @FindBy(id = "searchBox")
    private WebElement searchBox;

    @FindBy(id = "firstName")
    private WebElement firstNameInput;

    @FindBy(id = "lastName")
    private WebElement lastNameInput;

    @FindBy(id = "userEmail")
    private WebElement emailInput;

    @FindBy(id = "age")
    private WebElement ageInput;

    @FindBy(id = "salary")
    private WebElement salaryInput;

    @FindBy(id = "department")
    private WebElement departmentInput;

    @FindBy(id = "submit")
    private WebElement submitButton;

    public WebTablesPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String baseUrl) {
        driver.get(baseUrl + PAGE_URL);
        // Use a more forgiving wait — just wait for the add button
        wait.waitForVisible(By.id("addNewRecordButton"));
    }

    public void clickAddNewRecord() {
        dismissAds();
        jsClick(addNewRecordButton);
        wait.waitForVisible(By.id("firstName"));
    }

    public void searchFor(String keyword) {
        type(searchBox, keyword);
        try { Thread.sleep(700); } catch (InterruptedException ignored) {}
    }

    public void fillRegistrationForm(String firstName, String lastName,
                                     String email, String age,
                                     String salary, String department) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(ageInput, age);
        type(salaryInput, salary);
        type(departmentInput, department);
    }

    public void submitForm() {
        dismissAds();
        jsClick(submitButton);
        try { Thread.sleep(700); } catch (InterruptedException ignored) {}
    }

    public void addRecord(String firstName, String lastName, String email,
                          String age, String salary, String department) {
        clickAddNewRecord();
        fillRegistrationForm(firstName, lastName, email, age, salary, department);
        submitForm();
    }

    public boolean isRecordPresent(String firstName) {
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        List<WebElement> cells = driver.findElements(
                By.xpath("//div[contains(@class,'rt-td') and normalize-space(text())='" + firstName + "']")
        );
        return !cells.isEmpty();
    }

    public void deleteRecord(String firstName) {
        // Find the row containing this firstName, then click delete inside it
        WebElement deleteBtn = driver.findElement(
                By.xpath("//div[contains(@class,'rt-td') and normalize-space(text())='" + firstName
                        + "']/ancestor::div[contains(@class,'rt-tr ')][1]//span[@title='Delete']")
        );
        scrollIntoView(deleteBtn);
        jsClick(deleteBtn);
        try { Thread.sleep(400); } catch (InterruptedException ignored) {}
    }

    public void editRecord(String firstName) {
        WebElement editBtn = driver.findElement(
                By.xpath("//div[contains(@class,'rt-td') and normalize-space(text())='" + firstName
                        + "']/ancestor::div[contains(@class,'rt-tr ')][1]//span[@title='Edit']")
        );
        scrollIntoView(editBtn);
        jsClick(editBtn);
    }
}