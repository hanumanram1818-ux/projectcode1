package com.egageBay.crm.SmokeTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.objectRepository.SalesPage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;


public class CreateDeal extends Baseclass {
	@Test(groups = { "smokeTest" })
	public void createnewDeal() throws EncryptedDocumentException, IOException {
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		Excelutility elib = new Excelutility();
		String Dealname = elib.getDataFromExcel("Sales", 1, 2) + randomno;
		String Dealamount = elib.getDataFromExcel("Sales", 1, 3);
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.MarketingDropdown();
		utilityclassobject.gettest().log(Status.INFO, "sales page is displayed");
		SalesPage sp = new SalesPage(driver);
		sp.Deal();
		utilityclassobject.gettest().log(Status.INFO, "Deal page is displayed");
		sp.CreatnewDeal(Dealname, Dealamount);
		utilityclassobject.gettest().log(Status.INFO, "new deal is created successfully");
		String txt = sp.DealName();
		Assert.assertTrue(txt.contains(Dealname));
		utilityclassobject.gettest().log(Status.INFO, "Deal name is verified");

	}
}
