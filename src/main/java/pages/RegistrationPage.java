package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class RegistrationPage {
	
	 WebDriver driver;

	    public RegistrationPage(WebDriver driver) {
	        this.driver = driver;
	    }
	    
	    public void clickRegisterLink() {

	        driver.findElement(By.linkText("Register"))
	              .click();

	    }
	    
	    public void enterFirstName(String fname) {
	        driver.findElement(By.id("customer.firstName"))
	              .sendKeys(fname);
	    }
	    
	    public String getFirstNameError() {

	        return driver.findElement(
	                By.id("customer.firstName.errors")
	        ).getText();

	    }
	    
	    public void enterLastName(String lname) {

	        driver.findElement(
	                By.id("customer.lastName"))
	                .sendKeys(lname);

	    }
	    
	    public void enterAddress(String address) {

	        driver.findElement(
	                By.id("customer.address.street"))
	                .sendKeys(address);

	    }
	    
	    public void enterCity(String city) {

	        driver.findElement(
	                By.id("customer.address.city"))
	                .sendKeys(city);

	    }
	    
	    public void enterState(String state) {

	        driver.findElement(
	                By.id("customer.address.state"))
	                .sendKeys(state);

	    }
	    
	    public void enterZipCode(String zip) {

	        driver.findElement(
	                By.id("customer.address.zipCode"))
	                .sendKeys(zip);

	    }
	    
	    public void enterPhone(String phone) {

	        driver.findElement(
	                By.id("customer.phoneNumber"))
	                .sendKeys(phone);

	    }
	    
	    public void enterSSN(String ssn) {

	        driver.findElement(
	                By.id("customer.ssn"))
	                .sendKeys(ssn);

	    }
	    
	    public void enterUsername(String username) {

	        driver.findElement(
	                By.id("customer.username"))
	                .sendKeys(username);

	    }
	    
	    public void enterPassword(String password) {

	        driver.findElement(
	                By.id("customer.password"))
	                .sendKeys(password);

	    }
	    
	    public void enterConfirmPassword(String password) {

	        driver.findElement(
	                By.id("repeatedPassword"))
	                .sendKeys(password);

	    }
	    
	    public void clickRegisterButton() {

	        driver.findElement(
	                By.xpath("//input[@value='Register']"))
	                .click();

	    }
	    
	    public String getSuccessMessage() {

	        return driver.findElement(
	                By.className("title"))
	                .getText();

	    }
	    
	    
	    

	}


