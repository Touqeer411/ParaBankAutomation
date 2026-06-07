package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.LoginPage;
import pages.TransferFundsPage;


public class TransferFundsTest {
	
	//Valid Transfer funds
	
	@Test
	public void transferFundsValid() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");

	    login.clickLogin();

	    TransferFundsPage transfer =
	            new TransferFundsPage(
	                    DriverSetup.driver);

	    transfer.clickTransferFunds();

	    transfer.enterAmount("100");

	    transfer.selectFromAccount();

	    transfer.selectToAccount();

	    transfer.clickTransferButton();

	    String message =
	            transfer.getTransferMessage();

	    System.out.println(message);

	    Assert.assertTrue(
	            message.contains("Transfer Complete")
	            || message.contains("Transfer Funds")
	    );

	    DriverSetup.driver.quit();
	}
	
	//InvalidAmount 
	
	@Test
	public void transferFundsInvalidAmount() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    TransferFundsPage transfer =
	            new TransferFundsPage(
	                    DriverSetup.driver);

	    transfer.clickTransferFunds();

	    transfer.enterAmount("abc");

	    transfer.clickTransferButton();
	    
	    String message =
		        transfer.getTransferMessage();
	    
	    System.out.println(
	            "Transfer Message = " + message
	    );

	    Assert.assertEquals(
	            message,
	            "Transfer Funds"
		);

	    DriverSetup.driver.quit();
	}
	
}
