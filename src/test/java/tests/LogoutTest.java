package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.LoginPage;
import pages.LogoutPage;


public class LogoutTest {
	
	@Test
    public void verifyLogoutFunctionality() {

        DriverSetup.setup();

        LoginPage login =
                new LoginPage(DriverSetup.driver);

        
        login.enterUsername("Dank");
        login.enterPassword("dank1234");
        
        login.clickLogin();

        LogoutPage logout =
                new LogoutPage(DriverSetup.driver);

        logout.clickLogout();

        String currentUrl =
                DriverSetup.driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("index")
                || currentUrl.contains("login")
        );

        DriverSetup.driver.quit();
    }
	
	@Test
	public void verifySessionTerminationAfterLogout() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");

	    login.clickLogin();

	    LogoutPage logout =
	            new LogoutPage(DriverSetup.driver);

	    logout.clickLogout();

	    Assert.assertTrue(
	            DriverSetup.driver
	                    .getPageSource()
	                    .contains("Customer Login")
	    );

	    DriverSetup.driver.quit();
	}

}
