package com.egageay.crm.SystemTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.CreatenewPage;
import com.engageBay.crm.objectRepository.DealPage;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.objectRepository.SalesPage;
import com.engageBay.crm.objectRepository.ServicePage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;


public class Task_statustransition_service_sales_deletedeal extends Baseclass {

	@Test(groups = {"SystemTest","regressionTest"})
	public void StatusTransition_deal_deletion() throws EncryptedDocumentException, IOException, InterruptedException {
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		Excelutility elib = new Excelutility();
		String DealName = elib.getDataFromExcel("System", 7, 1) + randomno;
		String DealAmount = elib.getDataFromExcel("System", 7, 2);
		String MileStone = elib.getDataFromExcel("System", 7, 3);
		String TaskName = elib.getDataFromExcel("System", 7, 4) + randomno;
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.Service();
		hp.CreateNew();
		hp.AddDeal();
		CreatenewPage cnp = new CreatenewPage(driver);
		cnp.Deal(DealName, MileStone, DealAmount);
		utilityclassobject.gettest().log(Status.INFO, "Deal is created successfully");
		String craeteddeal = cnp.Dealinfo();
		Assert.assertTrue(craeteddeal.contains(DealName));
		utilityclassobject.gettest().log(Status.INFO, "Deal is vrified");
		hp.CreateNew();
		String date = jlib.getRequiredDateYYYYMMDD(30);
		cnp.AddTask(TaskName, date);
		utilityclassobject.gettest().log(Status.INFO, "task is created successfully");
		String createdTask = cnp.TaskInfo();
		Assert.assertTrue(createdTask.contains(TaskName));
		utilityclassobject.gettest().log(Status.INFO, "Task is verified successfully");
		ServicePage sarp = new ServicePage(driver);
		sarp.ServiveDropDown();
		utilityclassobject.gettest().log(Status.INFO, "Sales page is displayed");
		SalesPage sp = new SalesPage(driver);
		sp.getTasks().click();
		sp.moveTasks(TaskName);
		utilityclassobject.gettest().log(Status.INFO, "Task is move to completed");
		String movedtask = driver.findElement(By.xpath("//h5[contains(text(),'Completed')]/ancestor::div[@class=' grid-column-inner']/descendant::span[contains(text(),'"+ TaskName + "')]")).getText();
 		Assert.assertTrue(movedtask.contains(TaskName));
		utilityclassobject.gettest().log(Status.INFO, "Task moved is verified");
		sp.getDealsbtn().click();
		DealPage dp = new DealPage(driver);
		utilityclassobject.gettest().log(Status.INFO, "Deal page is displayed");
		dp.search(DealName);
		dp.clickonDeal(DealName);
		dp.DeleteDeal();
		utilityclassobject.gettest().log(Status.INFO, "Deal is deleted");
	}
}
