package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransferFundsPage {
	WebDriver driver;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }
    
    public void clickTransferFunds() {

        driver.findElement(
                By.linkText("Transfer Funds"))
                .click();
    }
    
    public void enterAmount(String amount) {

        driver.findElement(
                By.id("amount"))
                .sendKeys(amount);
    }
    
    public void selectFromAccount() {

        driver.findElement(
                By.id("fromAccountId"))
                .click();
    }
    
    public void selectToAccount() {

        driver.findElement(
                By.id("toAccountId"))
                .click();
    }
    
    public void clickTransferButton() {

        driver.findElement(
                By.xpath("//input[@value='Transfer']"))
                .click();
    }
    
    public String getTransferMessage() {

        return driver.findElement(
                By.className("title"))
                .getText();
    }
    
}
