package tests;

import org.testng.annotations.Test;
import org.testng.Assert;

import base.DriverSetup;
import pages.RegistrationPage;

import org.openqa.selenium.By;

public class RegistrationTest {
	
	//Scenario 8
	
	@Test
    public void registerNewUser() {

        DriverSetup.setup();

        RegistrationPage reg =
                new RegistrationPage(DriverSetup.driver);

        reg.clickRegisterLink();

        reg.enterFirstName("Toushif");
        reg.enterLastName("imran");

        reg.enterAddress("Babu Talab");

        reg.enterCity("Asansol");

        reg.enterState("West Bengal");

        reg.enterZipCode("713302");

        reg.enterPhone("9609491126");

        reg.enterSSN("123456789");

        reg.enterUsername("Dank");

        reg.enterPassword("dank1234");

        reg.enterConfirmPassword("dank1234");

        reg.clickRegisterButton();
        
        String message =
                reg.getSuccessMessage();

        Assert.assertTrue(
                message.contains("Welcome")
        ); 

        DriverSetup.driver.quit();

    }
	
	//Scenario 9
	
	@Test
	public void registerWithMissingFields() {

	    DriverSetup.setup();

	    RegistrationPage reg =
	            new RegistrationPage(DriverSetup.driver);

	    // Open Registration Page
	    reg.clickRegisterLink();

	    // Leave mandatory fields blank
	    reg.enterFirstName("");
	    reg.enterLastName("");

	    // Click Register
	    reg.clickRegisterButton();

	    // Verify validation message is displayed
	    String error = reg.getFirstNameError();

	    System.out.println("Error Message: " + error);

	    Assert.assertTrue(
	            error.length() > 0
	    );

	    DriverSetup.driver.quit();
	}
	
	
}
	 


