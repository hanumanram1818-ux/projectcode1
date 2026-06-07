package com.engageBay.crm.Baseutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.objectRepository.LoginPage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;
import com.engageBay.crm.webdriverutility.webDriverutility;
import com.engageBay.crm.fileutility.Excelutility;

 
public class Baseclass {

	 
		public javautility jlib = new javautility();
		public webDriverutility wlib = new webDriverutility();
		public Excelutility elib = new Excelutility();

		public WebDriver driver = null;
		public static  WebDriver sdriver=null;

//		@Parameters({"browser"})
		@BeforeClass(alwaysRun = true)
		public void Bc(/*@Optional("Chrome") String browser*/) throws IOException, InterruptedException {
			System.out.println("Before class");
			Thread.sleep(2000);
			String BROWSER = "chrome";

			if (BROWSER.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();

			} else if (BROWSER.equalsIgnoreCase("chrome")) {
				driver= new ChromeDriver();
				//driver.manage().window().maximize();
				 

			}
			else
			{
				driver=new ChromeDriver();
			}
			sdriver= driver;
			//driver.manage().window().maximize();

			utilityclassobject.setDriver(driver);
			
			 
	         wlib.waitForPageLoad(driver);
	}

		@BeforeMethod(alwaysRun = true)
		public void Bm() throws IOException, InterruptedException {
			System.out.println("Before method");
			//Thread.sleep(2000);

			driver.get("https://dev.engagebay.com/");
			wlib.waitForPageLoad(driver);
			//Thread.sleep(2000);

			String USERNAME = "Rajeevnandi";
			System.out.println(USERNAME);
			String PASSWORD = "Raj@123";
			LoginPage lp = new LoginPage(driver);
			lp.getloginToapp(USERNAME, PASSWORD);

		}
		

		@AfterMethod(alwaysRun = true)
		public void Am() throws InterruptedException {
			Thread.sleep(2000);
			System.out.println("After method");
			HomePage hp = new HomePage(driver);
			hp.ImageIcom();
			hp.Logout();
		}

		@AfterClass(alwaysRun = true)
		public void Ac() throws InterruptedException {
			System.out.println("After class");
			Thread.sleep(2000);

			driver.quit();
	}
	
	
	
	
	
	
		
	

}
