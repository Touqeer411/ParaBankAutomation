package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.DriverSetup;
import pages.LoginPage;
import pages.BillPayPage;


//Valid details
public class BillPayTest {
	@Test
	public void validBillPayment() {

	    DriverSetup.setup();

	    LoginPage login =
	        new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	        new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    bill.enterPayeeName("Electric Company");

	    bill.enterAddress("Street 1");

	    bill.enterCity("Delhi");

	    bill.enterState("Delhi");

	    bill.enterZipCode("110001");

	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("12345");

	    bill.verifyAccountNumber("12345");

	    bill.enterAmount("100");

	    bill.clickSendPayment();

	    String message =
	        bill.getSuccessMessage();

	    Assert.assertTrue(
	        message.contains("Bill Payment")
	    );

	    DriverSetup.driver.quit();
	}
	
	//Invalid details
	
	@Test
	public void payBillWithBlankPayeeName() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	            new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    // Leave Payee Name blank
	    bill.enterPayeeName("");

	    bill.enterAddress("Street 1");
	    bill.enterCity("Delhi");
	    bill.enterState("Delhi");
	    bill.enterZipCode("110001");
	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("12345");
	    bill.verifyAccountNumber("12345");

	    bill.enterAmount("100");

	    bill.clickSendPayment();
	    
	    String error =
	            bill.getErrorMessage();

	    Assert.assertTrue(
	            error.length() > 0
	    );

	    DriverSetup.driver.quit();
	}
	
	//Blank Payee name
	
	@Test
	public void PayBillWithBlankPayeeName() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	            new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    bill.enterPayeeName("");

	    bill.enterAddress("Street 1");
	    bill.enterCity("Delhi");
	    bill.enterState("Delhi");
	    bill.enterZipCode("110001");
	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("12345");
	    bill.verifyAccountNumber("12345");

	    bill.enterAmount("100");

	    bill.clickSendPayment();

	    DriverSetup.driver.quit();
	}
	
	//Blank account no.
	@Test
	public void payBillWithBlankAccountNumber() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	            new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    bill.enterPayeeName("Electric Board");
	    bill.enterAddress("Street 1");
	    bill.enterCity("Delhi");
	    bill.enterState("Delhi");
	    bill.enterZipCode("110001");
	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("");
	    bill.verifyAccountNumber("");

	    bill.enterAmount("100");

	    bill.clickSendPayment();

	    DriverSetup.driver.quit();
	}
	
	//Blank account no.
	@Test
	public void payBillWithBlankAmount() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	            new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    bill.enterPayeeName("Electric Board");
	    bill.enterAddress("Street 1");
	    bill.enterCity("Delhi");
	    bill.enterState("Delhi");
	    bill.enterZipCode("110001");
	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("12345");
	    bill.verifyAccountNumber("12345");

	    bill.enterAmount("");

	    bill.clickSendPayment();

	    DriverSetup.driver.quit();
	}
	
	//Account no. do not match
	@Test
	public void payBillWithDifferentAccountNumbers() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	            new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    bill.enterPayeeName("Electric Board");
	    bill.enterAddress("Street 1");
	    bill.enterCity("Delhi");
	    bill.enterState("Delhi");
	    bill.enterZipCode("110001");
	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("12345");
	    bill.verifyAccountNumber("99999");

	    bill.enterAmount("100");

	    bill.clickSendPayment();

	    DriverSetup.driver.quit();
	}
	
	//Negative Amount
	@Test
	public void payBillWithNegativeAmount() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    
	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	            new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    bill.enterPayeeName("Electric Board");
	    bill.enterAddress("Street 1");
	    bill.enterCity("Delhi");
	    bill.enterState("Delhi");
	    bill.enterZipCode("110001");
	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("12345");
	    bill.verifyAccountNumber("12345");

	    bill.enterAmount("-100");

	    bill.clickSendPayment();

	    DriverSetup.driver.quit();
	}
	
	//Confirmation message
	@Test
	public void verifyBillPaymentConfirmationMessage() {

	    DriverSetup.setup();

	    LoginPage login =
	            new LoginPage(DriverSetup.driver);

	    login.enterUsername("Dank");
	    login.enterPassword("dank1234");
	    
	    login.clickLogin();

	    BillPayPage bill =
	            new BillPayPage(DriverSetup.driver);

	    bill.clickBillPay();

	    bill.enterPayeeName("Electric Board");
	    bill.enterAddress("Street 1");
	    bill.enterCity("Delhi");
	    bill.enterState("Delhi");
	    bill.enterZipCode("110001");
	    bill.enterPhone("9999999999");

	    bill.enterAccountNumber("12345");
	    bill.verifyAccountNumber("12345");

	    bill.enterAmount("100");

	    bill.clickSendPayment();

	    String message =
	            bill.getSuccessMessage();
	    
	    System.out.println(
	            "Bill Pay Message = " + message
	    );

	    Assert.assertEquals(
	            message,
	            "Bill Payment Service"
	    );

	    DriverSetup.driver.quit();
	}
	
} 