package com.yuvraj.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ExtentReportsManager {
    private static ExtentReports extentReports;
    private static ExtentTest extentTest;

    public static ExtentReports getExtentReports(){
        if(extentReports == null){
            // create path for report
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String timestamp = now.format(formatter);
            String reportPath = "reports/html/ExtentReport_"+timestamp+".html";

            // create a new reporter instance with the report path
            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);

            // set document title and report name
            reporter.config().setDocumentTitle("Automation Test Report");
            reporter.config().setReportName("Test Execution Report");

            // create new instance of ExtentReports
            extentReports = new ExtentReports();
            // attach reporter to the extentReports
            extentReports.attachReporter(reporter);
        }

        return extentReports;
    }


    public static ExtentTest createTest(String testName){
        extentTest = getExtentReports().createTest(testName);
        return extentTest;
    }

    public static String captureScreenshot(WebDriver driver, String screenshotName){
        try{
            byte[] src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            Path path = Path.of("reports/screenshots");

            if(!Files.exists(path)){
                Files.createDirectories(path);
            }

            String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());
            String fileName = screenshotName+"_" +timeStamp+".png";

            String filePath = "reports/screenshots/" + fileName;

            String ssPath = Path.of(filePath).toAbsolutePath().toString();

            try(OutputStream os = new FileOutputStream(ssPath)){
                os.write(src);
            }

            return "../screenshots/"+fileName;
        } catch (Exception e) {
            Log.error(e.getMessage());
            return null;
        }
    }
}
