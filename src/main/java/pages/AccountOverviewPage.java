package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountOverviewPage {

	    WebDriver driver;

	    public AccountOverviewPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public String getAccountOverviewTitle() {

	        return driver.findElement(
	                By.className("title"))
	                .getText();
	    }
	    
	   //Get first account number
	    
	    public String getAccountNumber() {

	        return driver.findElement(
	                By.xpath("(//table[@id='accountTable']//a)[1]"))
	                .getText();
	    }
	    
	    //Get first account balance
	    
	    public String getAccountBalance() {

	        return driver.findElement(
	                By.xpath("(//table[@id='accountTable']//td)[2]"))
	                .getText();
	    }

	}

 
