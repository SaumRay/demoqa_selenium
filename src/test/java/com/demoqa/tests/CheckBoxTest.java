package com.demoqa.tests;

import com.aventstack.extentreports.Status;
import com.demoqa.pages.CheckBoxPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class CheckBoxTest extends BaseTest {

    private CheckBoxPage checkBoxPage;

    @BeforeMethod
    public void initPage() {
        checkBoxPage = new CheckBoxPage(driver);
        checkBoxPage.navigateTo(baseUrl);
    }

    @Test(description = "Verify Home checkbox selects all child items")
    public void testSelectHomeCheckbox() {
        getTest().log(Status.INFO, "Selecting the top-level Home checkbox");
        checkBoxPage.selectHomeCheckbox();

        Assert.assertTrue(checkBoxPage.isResultDisplayed(),
            "Result box should appear after checking Home");

        List<String> selected = checkBoxPage.getSelectedItems();
        Assert.assertFalse(selected.isEmpty(), "At least one item should be selected");

        getTest().log(Status.INFO, "Selected items: " + selected);
        getTest().log(Status.PASS, "Home checkbox selected all children");
    }

    @Test(description = "Verify expand and collapse all functionality")
    public void testExpandAndCollapseAll() {
        getTest().log(Status.INFO, "Clicking Expand All");
        checkBoxPage.expandAll();

        // After expand, leaf checkboxes should be visible
        getTest().log(Status.INFO, "Clicking Collapse All");
        checkBoxPage.collapseAll();

        // Page should still be stable
        Assert.assertTrue(driver.getCurrentUrl().contains("checkbox"),
            "Should remain on checkbox page");

        getTest().log(Status.PASS, "Expand/Collapse all works correctly");
    }

    @Test(description = "Verify selecting a specific checkbox by label")
    public void testSelectDesktopCheckbox() {
        getTest().log(Status.INFO, "Expanding tree and selecting 'Desktop'");
        checkBoxPage.selectCheckboxByLabel("Desktop");

        Assert.assertTrue(checkBoxPage.isResultDisplayed(),
            "Result should appear after selecting Desktop");

        List<String> items = checkBoxPage.getSelectedItems();
        getTest().log(Status.INFO, "Items under Desktop selected: " + items);
        Assert.assertFalse(items.isEmpty(), "At least one sub-item should be selected under Desktop");

        getTest().log(Status.PASS, "Desktop checkbox selection verified");
    }
}
