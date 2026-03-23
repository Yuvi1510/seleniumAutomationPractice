package com.yuvraj.base;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.yuvraj.utils.ExtentReportsManager;
import com.yuvraj.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extentReports;
    protected static ExtentTest test;

    @BeforeSuite
    public void setupReport(){
        extentReports = ExtentReportsManager.getExtentReports();
    }

    @AfterSuite
    public void teardownReport(){
        extentReports.flush();
    }

    @BeforeMethod
    public void setUp(){
        Log.info("Starting web driver...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Log.info("Navigating to URL...");
        driver.get("https://admin-demo.nopcommerce.com/login");
    }

    @AfterMethod
    public void tearDown(ITestResult result){
        if(result.getStatus() == ITestResult.FAILURE){
            String ssPath = ExtentReportsManager.captureScreenshot(driver,"Login failure");
            test.fail("Test Failed. Screenshot attached.",
                    MediaEntityBuilder.createScreenCaptureFromPath(ssPath).build());
        }

        if(driver != null){
            Log.info("Closing the browser...");
            driver.quit();
        }
    }
}
