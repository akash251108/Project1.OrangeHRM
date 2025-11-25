package com.CRM.Page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AdminPage {
	WebDriver driver;

    // Locators
    By leftMenu = By.xpath("//ul[@class='oxd-main-menu']/li");
    By adminOption = By.xpath("//span[text()='Admin']");

    By usernameSearch = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    By userRoleDropdown = By.xpath("(//div[@class='oxd-select-text-input'])[1]");
    By statusDropdown = By.xpath("(//div[@class='oxd-select-text-input'])[2]");
    By dropdownOptions = By.xpath("//div[@role='listbox']//span");

    By searchBtn = By.xpath("//button[@type='submit']");
    By resetBtn = By.xpath("//button[text()=' Reset ']");

    By records = By.xpath("//div[@class='oxd-table-card']");

    // Constructor
    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    // 1. Count left menu options
    public int MenuOptionsPrintCount() {
    	List<WebElement>AdminMenu= driver.findElements(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li/a/span"));
        System.out.println("Total Menu: "+ AdminMenu.size());
    	for(WebElement m:AdminMenu)
        {
        	System.out.println(m.getText());
        }
      
        return AdminMenu.size();
    }

    // Click Admin menu
    public void clickAdminMenu() {
        driver.findElement(adminOption).click();
    }

    // 2. Search by Username
    public void searchByUserName(String uname) throws InterruptedException {
        driver.findElement(usernameSearch).clear();
        driver.findElement(usernameSearch).sendKeys(uname);
        driver.findElement(searchBtn).click();
        Thread.sleep(2000);
    }

    // 3. Search by User Role
    public void searchByUserRole(String role) {
        driver.findElement(userRoleDropdown).click();
        List<WebElement> list = driver.findElements(dropdownOptions);
        for (WebElement opt : list) {
            if (opt.getText().equals(role)) {
                opt.click();
                break;
            }
        }
        driver.findElement(searchBtn).click();
    }

    // 4. Search by Status
    public void searchByUserStatus(String status) {
        driver.findElement(statusDropdown).click();
        List<WebElement> list = driver.findElements(dropdownOptions);
        for (WebElement opt : list) {
            if (opt.getText().equals(status)) {
                opt.click();
                break;
            }
        }
        driver.findElement(searchBtn).click();
    }

    // Count rows in table
    public int getRecordCount() {
        return driver.findElements(records).size();
    }

    // Refresh page
    public void refreshPage() {
        driver.findElement(resetBtn).click();
    }
}


