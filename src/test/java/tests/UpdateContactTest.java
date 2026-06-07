package tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import base.DriverSetup;
import pages.LoginPage;
import pages.UpdateContactPage;


public class UpdateContactTest {
    @Test
    public void navigateToUpdateContactPage() {

        DriverSetup.setup();

        LoginPage login =
                new LoginPage(DriverSetup.driver);

        login.enterUsername("Dank");
        login.enterPassword("dank1234");
        
        login.clickLogin();

        UpdateContactPage update =
                new UpdateContactPage(
                        DriverSetup.driver);

        update.clickUpdateContactInfo();

        DriverSetup.driver.quit();
    }
    
    @Test
    public void updateContactValid() {

        DriverSetup.setup();

        LoginPage login =
                new LoginPage(DriverSetup.driver);
        
        login.enterUsername("Dank");
        login.enterPassword("dank1234");
        
        login.clickLogin();

        UpdateContactPage update =
                new UpdateContactPage(
                        DriverSetup.driver);

        update.clickUpdateContactInfo();

        update.enterFirstName("Rahul");

        update.enterLastName("Sharma");

        update.enterAddress("MG Road");

        update.enterCity("Bangalore");

        update.enterState("Karnataka");

        update.enterZipCode("560001");

        update.enterPhone("9876543210");

        update.clickUpdateProfile();
        
        String message =
                update.getSuccessMessage();

        System.out.println(message);
        
        Assert.assertTrue(
                message.length() > 0
        );

        DriverSetup.driver.quit();
    }
    
    @Test
    public void updateContactInvalid() {

        DriverSetup.setup();

        LoginPage login =
                new LoginPage(DriverSetup.driver);

        login.enterUsername("Dank");
        login.enterPassword("dank1234");
        
        login.clickLogin();

        UpdateContactPage update =
                new UpdateContactPage(
                        DriverSetup.driver);

        update.clickUpdateContactInfo();

        update.enterFirstName("");

        update.enterLastName("");

        update.clickUpdateProfile();

        DriverSetup.driver.quit();
    }
	 

}
