package com.CRM.Test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.CRM.Page.LoginPage;


public class LoginTest {
WebDriver driver;
LoginPage login;


@BeforeClass
public void setUp() {
    driver = new EdgeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://opensource-demo.orangehrmlive.com/");
    login = new LoginPage(driver);
}

@Test
public void validLoginTest() {
    login.enterUsername("Admin");
    login.enterPassword("admin123");
    login.clickLogin();

    Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"),
            "Login failed for valid credentials");
}

@AfterClass
public void tearDown() {
    driver.quit();
}
}
