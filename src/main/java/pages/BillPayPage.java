package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage {
	
	 WebDriver driver;

	    public BillPayPage(WebDriver driver) {
	        this.driver = driver;
	    }
	    
	    //Bill Pay Menu Method
	    
	    public void clickBillPay() {

	        driver.findElement(
	            By.linkText("Bill Pay")
	        ).click();

	    }
	    
	    // Payee name
	    public void enterPayeeName(String name) {

	        driver.findElement(
	            By.name("payee.name")
	        ).sendKeys(name);

	    }
	  
	    //Address 
	    public void enterAddress(String address) {

	        driver.findElement(
	            By.name("payee.address.street")
	        ).sendKeys(address);

	    }
	    
	    //City
	    public void enterCity(String city) {

	        driver.findElement(
	            By.name("payee.address.city")
	        ).sendKeys(city);

	    }
	    
	    //State
	    public void enterState(String state) {

	        driver.findElement(
	            By.name("payee.address.state")
	        ).sendKeys(state);

	    }
	    
	    //Zip code
	    public void enterZipCode(String zip) {

	        driver.findElement(
	            By.name("payee.address.zipCode")
	        ).sendKeys(zip);

	    }
	    
	    //Phone no.
	    public void enterPhone(String phone) {

	        driver.findElement(
	            By.name("payee.phoneNumber")
	        ).sendKeys(phone);

	    }
	    
	    //Account no.
	    public void enterAccountNumber(String account) {

	        driver.findElement(
	            By.name("payee.accountNumber")
	        ).sendKeys(account);

	    }
	    
	    //Verify Account no.
	    public void verifyAccountNumber(String account) {

	        driver.findElement(
	            By.name("verifyAccount")
	        ).sendKeys(account);

	    }
	    
	    //Amount
	    public void enterAmount(String amount) {

	        driver.findElement(
	            By.name("amount")
	        ).sendKeys(amount);

	    }
	    
	    //Send payment button
	    public void clickSendPayment() {

	        driver.findElement(
	            By.xpath("//input[@value='Send Payment']")
	        ).click();

	    }
	    
	    //Success message
	    public String getSuccessMessage() {
	    	
	    	System.out.println(driver.getPageSource());

	        return driver.findElement(
	            By.className("title")
	        ).getText();

	    }
	    
	    public String getErrorMessage() {

	        return driver.findElement(
	                By.className("error"))
	                .getText();
	    }
	    
	   

}
