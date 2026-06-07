package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.AccountOverviewPage;
import pages.LoginPage;


public class AccountOverviewTest {
	
	@Test
	public void verifyAccountOverviewPage() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");

	    login.clickLogin();

	    AccountOverviewPage account =
	            new AccountOverviewPage(
	                    DriverSetup.driver);

	    String title =
	            account.getAccountOverviewTitle();

	    Assert.assertEquals(
	            title,
	            "Accounts Overview");

	    DriverSetup.driver.quit();
	}
	
	@Test
	public void verifyAccountDetailsDisplayed() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    AccountOverviewPage account =
	            new AccountOverviewPage(
	                    DriverSetup.driver);

	    String accountNumber =
	            account.getAccountNumber();

	    String balance =
	            account.getAccountBalance();

	    System.out.println(
	            "Account Number: "
	                    + accountNumber);

	    System.out.println(
	            "Balance: "
	                    + balance);

	    Assert.assertFalse(
	            accountNumber.isEmpty());

	    Assert.assertFalse(
	            balance.isEmpty());

	    DriverSetup.driver.quit();
	}
	
}
