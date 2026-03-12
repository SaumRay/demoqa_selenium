package com.demoqa.tests;

import com.aventstack.extentreports.Status;
import com.demoqa.pages.TextBoxPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    private TextBoxPage textBoxPage;

    @BeforeMethod
    public void initPage() {
        textBoxPage = new TextBoxPage(driver);
        textBoxPage.navigateTo(baseUrl);
    }

    @Test(description = "Verify form submission with all fields filled")
    public void testTextBoxFormSubmission() {
        getTest().log(Status.INFO, "Filling Text Box form with valid data");

        textBoxPage.fillAndSubmitForm(
            "John Doe",
            "john.doe@example.com",
            "123 Main Street, Springfield",
            "456 Oak Avenue, Shelbyville"
        );

        getTest().log(Status.INFO, "Verifying output section is displayed");
        Assert.assertTrue(textBoxPage.isOutputDisplayed(), "Output section should be visible after submit");

        Assert.assertTrue(textBoxPage.getOutputName().contains("John Doe"),
            "Output name should contain 'John Doe'");
        Assert.assertTrue(textBoxPage.getOutputEmail().contains("john.doe@example.com"),
            "Output email should be correct");

        getTest().log(Status.PASS, "Text Box form submission verified successfully");
    }

    @Test(description = "Verify form with only required fields")
    public void testTextBoxWithNameOnly() {
        getTest().log(Status.INFO, "Filling Text Box form with name only");

        textBoxPage.fillFullName("Jane Smith");
        textBoxPage.clickSubmit();

        Assert.assertTrue(textBoxPage.isOutputDisplayed(),
            "Output section should appear even with just name filled");
        Assert.assertTrue(textBoxPage.getOutputName().contains("Jane Smith"),
            "Output should display the entered name");
    }

    @Test(description = "Verify all output fields match inputs")
    public void testAllOutputFieldsMatch() {
        String name = "Alice Wonderland";
        String email = "alice@wonderland.com";
        String currentAddr = "Rabbit Hole Lane, Wonderland";
        String permanentAddr = "Queen's Palace, Hearts Kingdom";

        textBoxPage.fillAndSubmitForm(name, email, currentAddr, permanentAddr);

        Assert.assertTrue(textBoxPage.getOutputName().contains(name),             "Name mismatch");
        Assert.assertTrue(textBoxPage.getOutputEmail().contains(email),            "Email mismatch");
        Assert.assertTrue(textBoxPage.getOutputCurrentAddress().contains(currentAddr),   "Current address mismatch");
        Assert.assertTrue(textBoxPage.getOutputPermanentAddress().contains(permanentAddr), "Permanent address mismatch");

        getTest().log(Status.PASS, "All output fields matched inputs correctly");
    }
}
