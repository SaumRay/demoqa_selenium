package com.demoqa.tests;

import com.aventstack.extentreports.Status;
import com.demoqa.pages.RadioButtonPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RadioButtonTest extends BaseTest {

    private RadioButtonPage radioButtonPage;

    @BeforeMethod
    public void initPage() {
        radioButtonPage = new RadioButtonPage(driver);
        radioButtonPage.navigateTo(baseUrl);
    }

    @Test(description = "Verify selecting 'Yes' radio shows correct message")
    public void testSelectYesRadio() {
        getTest().log(Status.INFO, "Clicking 'Yes' radio button");
        radioButtonPage.selectYes();

        Assert.assertTrue(radioButtonPage.isSuccessMessageDisplayed(),
            "Success message should appear after selecting Yes");
        Assert.assertEquals(radioButtonPage.getSuccessMessage(), "Yes",
            "Success text should read 'Yes'");

        getTest().log(Status.PASS, "'Yes' radio verified");
    }

    @Test(description = "Verify selecting 'Impressive' radio shows correct message")
    public void testSelectImpressiveRadio() {
        getTest().log(Status.INFO, "Clicking 'Impressive' radio button");
        radioButtonPage.selectImpressive();

        Assert.assertTrue(radioButtonPage.isSuccessMessageDisplayed(),
            "Success message should appear");
        Assert.assertEquals(radioButtonPage.getSuccessMessage(), "Impressive",
            "Success text should read 'Impressive'");

        getTest().log(Status.PASS, "'Impressive' radio verified");
    }

    @Test(description = "Verify 'No' radio button is disabled")
    public void testNoRadioIsDisabled() {
        getTest().log(Status.INFO, "Checking if 'No' radio is disabled");
        Assert.assertTrue(radioButtonPage.isNoRadioDisabled(),
            "'No' radio button should be disabled on DemoQA");
        getTest().log(Status.PASS, "'No' radio is correctly disabled");
    }

    @Test(description = "Verify switching between radio buttons")
    public void testSwitchingRadioButtons() {
        radioButtonPage.selectYes();
        Assert.assertEquals(radioButtonPage.getSuccessMessage(), "Yes");

        radioButtonPage.selectImpressive();
        Assert.assertEquals(radioButtonPage.getSuccessMessage(), "Impressive",
            "Selection should update to 'Impressive' after switching");

        getTest().log(Status.PASS, "Radio button switching works correctly");
    }
}
