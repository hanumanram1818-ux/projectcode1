package com.engageBay.crm.IntegrationTest;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.objectRepository.SalesPage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;


public class ChangetaskStatus extends Baseclass {

	@Test(groups = {"IntegrationTest","regressionTest"})
	public void ChangTaskAndDelete() throws EncryptedDocumentException, IOException, InterruptedException {
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		Excelutility elib = new Excelutility();
		String name = elib.getDataFromExcel("Integration", 4, 1) + randomno;
		String Taskstatus = elib.getDataFromExcel("Integration", 4, 2);
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.MarketingDropdown();
		utilityclassobject.gettest().log(Status.INFO, "Sales page is displayed");
		SalesPage sp = new SalesPage(driver);
		sp.createNewtask(name, Taskstatus);
		String infotask = sp.TaskInformation();
		Assert.assertTrue(infotask.contains(name));
		utilityclassobject.gettest().log(Status.INFO, "Task created successfully with not status as not started");
		sp.moveTasks(name);
		utilityclassobject.gettest().log(Status.INFO, "Task success fully move from not started to completed");
		Thread.sleep(2000);
		String txt3 = driver.findElement(By.xpath("//div[text()='completed']/ancestor::div[@class=' grid-column-inner']/descendant::span[contains(text(),'"+ name + "')]")).getText();
		Assert.assertTrue(txt3.contains(name));
		utilityclassobject.gettest().log(Status.INFO, "Task moved to completed is verified");
		sp.CompletedList();
		utilityclassobject.gettest().log(Status.INFO, "Task is deleted successfully");
	}
}
