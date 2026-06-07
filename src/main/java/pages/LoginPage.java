package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	  WebDriver driver;

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void enterUsername(String user) {

	        driver.findElement(
	            By.name("username")
	        ).sendKeys(user);
	    }

	    public void enterPassword(String pass) {

	        driver.findElement(
	            By.name("password")
	        ).sendKeys(pass);
	    }

	    public void clickLogin() {

	        driver.findElement(
	            By.xpath("//input[@value='Log In']")
	        ).click();
	    }
	    
	    public boolean isLoginButtonDisplayed() {

	        return driver.findElement(
	            By.xpath("//input[@value='Log In']")
	        ).isDisplayed();
	    }
	    
	    //Get ErrorMessage
	    public String getErrorMessage() {

	        String text =
	                driver.findElement(
	                        By.className("error")
	                ).getText();

	        System.out.println(
	                "Error Element Text = " + text
	        );

	        return text;
	    }
	    
	   
	}


