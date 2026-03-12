package com.demoqa.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.demoqa.config.ConfigReader;
import com.demoqa.utils.DriverManager;
import com.demoqa.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @BeforeSuite
    public void setupReport() {
        String reportPath = ConfigReader.getReportPath() + "TestReport.html";
        new java.io.File(ConfigReader.getReportPath()).mkdirs();

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("DemoQA Automation Report");
        spark.config().setReportName("Selenium TestNG Suite");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Browser", ConfigReader.getBrowser());
        extent.setSystemInfo("Base URL", ConfigReader.getBaseUrl());
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java", System.getProperty("java.version"));
    }

    @BeforeMethod
    public void setUp(Method method) {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();
        baseUrl = ConfigReader.getBaseUrl();

        ExtentTest extentTest = extent.createTest(method.getName());
        test.set(extentTest);
        getTest().log(Status.INFO, "Test started: " + method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ScreenshotUtils.capture(driver, result.getName());
            getTest().fail("Test FAILED: " + result.getThrowable().getMessage());
            getTest().addScreenCaptureFromPath(screenshotPath);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            getTest().pass("Test PASSED");
        } else {
            getTest().skip("Test SKIPPED");
        }

        DriverManager.quitDriver();
    }

    @AfterSuite
    public void tearDownReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("✅ Extent Report generated at: " + ConfigReader.getReportPath());
        }
    }

    public static ExtentTest getTest() {
        return test.get();
    }
}
