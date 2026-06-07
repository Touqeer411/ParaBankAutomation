package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.LoginPage;

//import for screenshot function
import utils.ScreenshotUtil;

public class LoginTest {

    @Test
    public void validLogin() {

        // Open Browser and Navigate to ParaBank
        DriverSetup.setup();

        // Create LoginPage Object
        LoginPage login = new LoginPage(DriverSetup.driver);

        // Enter Login Credentials
        
        login.enterUsername("Dank");
        login.enterPassword("dank1234");

        // Click Login
        login.clickLogin();

        // Close Browser
        DriverSetup.driver.quit();
    }
    
    //For invalid username and correct password
    
    @Test
    public void invalidUsernameLogin() {

        DriverSetup.setup();

        LoginPage login =
             new LoginPage(DriverSetup.driver);

        login.enterUsername("wrongUser");

        login.enterPassword("dank1234");

        login.clickLogin();

        DriverSetup.driver.quit();
    }
    
    //For correct username and invalid password
    
    @Test
    public void invalidPasswordLogin() {

        DriverSetup.setup();

        LoginPage login =
            new LoginPage(DriverSetup.driver);

        login.enterUsername("Dank");

        login.enterPassword("wrongPassword");

        login.clickLogin();

        DriverSetup.driver.quit();
    }
    
    //For Blank login
    
    @Test
    public void blankLogin() {

        DriverSetup.setup();

        LoginPage login =
             new LoginPage(DriverSetup.driver);

        login.enterUsername("");

        login.enterPassword("");

        login.clickLogin();

        DriverSetup.driver.quit();
    }
    
    //Verify LoginButton
    
    @Test
    public void verifyLoginButton() {

        DriverSetup.setup();

        LoginPage login =
            new LoginPage(DriverSetup.driver);

        System.out.println(
           login.isLoginButtonDisplayed()
        );

        DriverSetup.driver.quit();
    }
    
    //Verify ErrorMessage
    
    @Test
    public void verifyErrorMessage() {

        DriverSetup.setup();

        LoginPage login =
            new LoginPage(DriverSetup.driver);

        login.enterUsername("wrongUser");

        login.enterPassword("wrongPassword");

        login.clickLogin();

        String error =
            login.getErrorMessage();
        
        System.out.println("Actual Error = [" + error + "]");
        
        System.out.println("Current URL = " +
                DriverSetup.driver.getCurrentUrl());

        System.out.println("Page Title = " +
                DriverSetup.driver.getTitle());
        
        Assert.assertTrue(
        	    DriverSetup.driver.getCurrentUrl().contains("index")
        	);

        System.out.println(error);

        DriverSetup.driver.quit();
    }
    
    
    //Screenshot code
    @Test
    public void captureHomePage() {

        DriverSetup.setup();

        ScreenshotUtil.takeScreenshot(
                DriverSetup.driver,
                "HomePage");

        DriverSetup.driver.quit();
    }
}