package tests;

import com.yuvraj.base.BaseTest;
import com.yuvraj.pages.LoginPage;
import com.yuvraj.utils.ExtentReportsManager;
import com.yuvraj.utils.Log;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    @Test
    public void testValidLogin(){
        Log.info("Starting login test...");
        test = ExtentReportsManager.createTest("Login Test");

        LoginPage loginPage = new LoginPage(super.driver);

        test.info("Navigated to login page");
        Log.info("Adding credentials...");
        loginPage.enterUsername("admin@yourstore.com");
        loginPage.enterPassword("admin");
        loginPage.clickLogin();

        test.info("Entered credentials and clicked login");
        System.out.println("Title: " + driver.getTitle());

        test.info("Verifying title");
        Log.info("Verifying page title");
        Assert.assertEquals(driver.getTitle(), "Just a moment...");
        test.info("Login test passed");
    }

    @Test
    public void testLoginWithInvalidEmail(){
        Log.info("Starting login test...");
        test = ExtentReportsManager.createTest("Login Test");

        LoginPage loginPage = new LoginPage(super.driver);

        test.info("Navigated to login page");
        Log.info("Adding credentials...");
        loginPage.enterUsername("aa@yourstore.com");
        loginPage.enterPassword("admin");
        loginPage.clickLogin();

        test.info("Entered credentials and clicked login");
        System.out.println("Title: " + driver.getTitle());

        test.info("Verifying title");
        Log.info("Verifying page title");
        Assert.assertEquals(driver.getTitle(), "Just...");
        test.info("Login test passed");
    }

}
