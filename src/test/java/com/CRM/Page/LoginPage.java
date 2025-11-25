package com.CRM.Page;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

    // Locators
	 By username = By.xpath("//input[@placeholder='Username']");
	    By password = By.xpath("//input[@placeholder='Password']");
	    By loginBtn = By.xpath("//button[@type='submit']");
	    
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Functions you required
    public void enterUsername(String un) {
    	 driver.findElement(username).sendKeys(un);
    }

    public void enterPassword(String pw) {
    	driver.findElement(password).sendKeys(pw);
    }

    public void clickLogin() {
    	 driver.findElement(loginBtn).click();
    }
}

