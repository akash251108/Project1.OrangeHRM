package com.CRM.Test;

import java.time.Duration;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.CRM.Page.AdminPage;
import com.CRM.Page.LoginPage;

public class AdminTest {
	WebDriver driver;
    LoginPage login;
    AdminPage admin;

    @BeforeClass
    public void setUp() {

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // login first
        login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();

        admin = new AdminPage(driver);
    }

    // 1. Get 12 menu options
    @Test
    public void testMenuOptionsCount() throws InterruptedException {
        int count = admin.MenuOptionsPrintCount();
       
        Thread.sleep(2000);
        Assert.assertEquals(count, 12);

        admin.clickAdminMenu();
    }

    // 2. Search by Username
    @Test
    public void testSearchByUserName() throws InterruptedException {
        admin.searchByUserName("Admin");
        Thread.sleep(2000);
        int recordCount = admin.getRecordCount();
        Thread.sleep(2000);
        System.out.println("Records found = " + recordCount);
        Thread.sleep(2000);
        Assert.assertTrue(recordCount > 0);
        admin.refreshPage();
    }

    // 3. Search by Role
    @Test
    public void testSearchByRole() throws InterruptedException {
        admin.searchByUserRole("Admin");
        int recordCount = admin.getRecordCount();
        System.out.println("Records found = " + recordCount);
        Thread.sleep(2000);
        Assert.assertTrue(recordCount > 0);
        admin.refreshPage();
    }

    // 4. Search by Status
    @Test
    public void testSearchByStatus() throws InterruptedException {
        admin.searchByUserStatus("Enabled");
        int recordCount = admin.getRecordCount();
        System.out.println("Records found = " + recordCount);
        Thread.sleep(2000);
        Assert.assertTrue(recordCount > 0);
    }

  
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
