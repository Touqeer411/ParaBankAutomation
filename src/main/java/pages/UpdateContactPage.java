package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UpdateContactPage {
	
	WebDriver driver;

    public UpdateContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickUpdateContactInfo() {

        driver.findElement(
                By.linkText("Update Contact Info")
        ).click();
    }
    
    //Details
    public void enterFirstName(String fname) {

        driver.findElement(
                By.id("customer.firstName"))
                .clear();

        driver.findElement(
                By.id("customer.firstName"))
                .sendKeys(fname);
    }

    public void enterLastName(String lname) {

        driver.findElement(
                By.id("customer.lastName"))
                .clear();

        driver.findElement(
                By.id("customer.lastName"))
                .sendKeys(lname);
    }

    public void enterAddress(String address) {

        driver.findElement(
                By.id("customer.address.street"))
                .clear();

        driver.findElement(
                By.id("customer.address.street"))
                .sendKeys(address);
    }

    public void enterCity(String city) {

        driver.findElement(
                By.id("customer.address.city"))
                .clear();

        driver.findElement(
                By.id("customer.address.city"))
                .sendKeys(city);
    }

    public void enterState(String state) {

        driver.findElement(
                By.id("customer.address.state"))
                .clear();

        driver.findElement(
                By.id("customer.address.state"))
                .sendKeys(state);
    }

    public void enterZipCode(String zip) {

        driver.findElement(
                By.id("customer.address.zipCode"))
                .clear();

        driver.findElement(
                By.id("customer.address.zipCode"))
                .sendKeys(zip);
    }

    public void enterPhone(String phone) {

        driver.findElement(
                By.id("customer.phoneNumber"))
                .clear();

        driver.findElement(
                By.id("customer.phoneNumber"))
                .sendKeys(phone);
    }

    public void clickUpdateProfile() {

        driver.findElement(
                By.xpath("//input[@value='Update Profile']"))
                .click();
    }
    
    public String getSuccessMessage() {

        return driver.findElement(
                By.className("title"))
                .getText();
    }

}
