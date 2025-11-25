package com.CRM.Scenario1;

import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;


public class Scenario1 {

    String epath = "E:\\ExcelData.xlsx";
    File file;
    FileInputStream fis;
    FileOutputStream fos;
    XSSFWorkbook wb;
    XSSFSheet sheet;
    XSSFRow row;
    XSSFCell cell;
    int index = 1;

    WebDriver driver;
    String expURL="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index",actURL;

    @Test(dataProvider = "getLoginData")
    public void loginToOHRM(String un, String pw) {

       
     // test = extent.createTest("Login Test: " + un);

        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input"))
                .sendKeys(un);
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"))
                .sendKeys(pw);
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).submit();

        actURL=driver.getCurrentUrl();
   	
   	   Assert.assertTrue(actURL.contains("dashboard"),"Invalid credentials");
       
    }

    @AfterMethod
    public void logout() throws IOException, InterruptedException {

    	    String path = "ScreenShots/Login_" + index + ".jpeg";;
    		Thread.sleep(2000);
          
            File ss = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(ss, new File(path));
           // test.addScreenCaptureFromPath(path);
    	
        System.out.println("Screenshot Captured");

        // Excel Write Pass/Fail
        row = sheet.getRow(index);
        if (row.getCell(2) == null) {
            cell = row.createCell(2);
        } else {
            cell = row.getCell(2);
        }

        if(driver.getCurrentUrl().contains("dashboard")) {
   		 
  		  
  		  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")).click();
  	  driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a")).click();
  		System.out.println("TestCase Pass");
  		
  		cell.setCellValue("Pass");
  		
  		 }
  		 else {
  			System.out.println("Invalid credentials\nTestCase Fail");
  			 cell.setCellValue("Fail");
  		 }
  	
  	  index++;
   }

    @DataProvider
    public Object[][] getLoginData() {
        int rows = sheet.getPhysicalNumberOfRows();
        String[][] loginData = new String[rows - 1][2];

        for (int i = 0; i < rows - 1; i++) {
            row = sheet.getRow(i + 1);
            for (int j = 0; j < 2; j++) {
                cell = row.getCell(j);
                loginData[i][j] = cell.getStringCellValue();
            }
        }
        return loginData;
    }

    @BeforeTest
    public void beforeTest() throws IOException {
        file = new File(epath);
        fis = new FileInputStream(file);
        wb = new XSSFWorkbook(fis);
        sheet = wb.getSheet("Sheet1");

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterTest
    public void afterTest() throws IOException {
        fos = new FileOutputStream(file);
        wb.write(fos);
        wb.close();
        fis.close();
        fos.close();
    }

  

}





