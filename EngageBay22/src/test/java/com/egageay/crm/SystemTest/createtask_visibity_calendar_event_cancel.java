package com.egageay.crm.SystemTest;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.CalendarPage;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.objectRepository.SalesPage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;

public class createtask_visibity_calendar_event_cancel extends Baseclass {

	@Test(groups = {"SystemTest","regressionTest"})
	public void CreateTask() throws EncryptedDocumentException, IOException, InterruptedException
	{
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		Excelutility elib = new Excelutility();
		String name = elib.getDataFromExcel("System", 4, 1) + randomno;
		String Taskstatus = elib.getDataFromExcel("System", 4, 2);
		String EventName = elib.getDataFromExcel("System", 4, 3)+randomno;
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.MarketingDropdown();
		utilityclassobject.gettest().log(Status.INFO, "Sales page is displayed");
		SalesPage sp = new SalesPage(driver);
		sp.createNewtask(name, Taskstatus);
		String infotask = sp.TaskInformation();
		Assert.assertTrue(infotask.contains(name));
		utilityclassobject.gettest().log(Status.INFO, "Task created successfully with status as not started");
		CalendarPage calp=new CalendarPage(driver);
		calp.Calendar();
		calp.TaskCheckBox();
		utilityclassobject.gettest().log(Status.INFO, "Task is visible inside calendar");
		javautility jliv= new javautility();
		String StartDate = jliv.getSystemDateYYYYMMDD();
		String EndDate=jliv.getRequiredDateYYYYMMDD(30);
		calp.newEvent(EventName, StartDate, EndDate);
		calp.TaskCheckBox();
		utilityclassobject.gettest().log(Status.INFO, "Event is visible inside calendar");
		driver.findElement(By.xpath("//span[contains(text(),'"+EventName+"')]")).click();
		Thread.sleep(2000);
		calp.getCancelbtn().click();
		utilityclassobject.gettest().log(Status.INFO, "Event is cancelled successfully");
		Thread.sleep(2000);
		calp.getYesbtn().click();
 	}
}
