package com.demoqa.tests;

import com.aventstack.extentreports.Status;
import com.demoqa.pages.WebTablesPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebTablesTest extends BaseTest {

    private WebTablesPage webTablesPage;

    @BeforeMethod
    public void initPage() {
        webTablesPage = new WebTablesPage(driver);
        webTablesPage.navigateTo(baseUrl);
    }

    @Test(description = "Verify adding a new record to the web table")
    public void testAddNewRecord() {
        getTest().log(Status.INFO, "Adding a new record to the web table");

        webTablesPage.addRecord(
            "Bruce", "Wayne", "batman@gotham.com",
            "35", "5000000", "Crime Fighting"
        );

        Assert.assertTrue(webTablesPage.isRecordPresent("Bruce"),
            "Newly added record 'Bruce' should be visible in the table");

        getTest().log(Status.PASS, "New record added and verified in table");
    }

    @Test(description = "Verify search functionality filters table records")
    public void testSearchRecord() {
        getTest().log(Status.INFO, "Searching for 'Cierra' in the table");
        webTablesPage.searchFor("Cierra");

        Assert.assertTrue(webTablesPage.isRecordPresent("Cierra"),
            "Cierra should appear in filtered results");

        getTest().log(Status.PASS, "Search filtered records correctly");
    }

    @Test(description = "Verify deleting a record from the table")
    public void testDeleteRecord() {
        getTest().log(Status.INFO, "Deleting record 'Kierra'");
        webTablesPage.deleteRecord("Kierra");

        Assert.assertFalse(webTablesPage.isRecordPresent("Kierra"),
            "Deleted record should no longer be in the table");

        getTest().log(Status.PASS, "Record deleted successfully");
    }

    @Test(description = "Verify adding and then searching a new record")
    public void testAddAndSearchRecord() {
        webTablesPage.addRecord(
            "Clark", "Kent", "superman@metropolis.com",
            "30", "100000", "Journalism"
        );

        webTablesPage.searchFor("Clark");

        Assert.assertTrue(webTablesPage.isRecordPresent("Clark"),
            "Newly added record should appear in search results");

        getTest().log(Status.PASS, "Add and search flow works end-to-end");
    }
}
