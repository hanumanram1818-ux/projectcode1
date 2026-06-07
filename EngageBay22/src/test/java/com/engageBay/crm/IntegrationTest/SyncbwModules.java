package com.engageBay.crm.IntegrationTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.ContactPage;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.objectRepository.SalesPage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;


public class SyncbwModules extends Baseclass {

	@Test(groups = {"IntegrationTest","regressionTest"})
	public void contactSyncbtwSalesandMarketingTest() throws EncryptedDocumentException, IOException {
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		Excelutility elib = new Excelutility();
		String Name = elib.getDataFromExcel("Integration", 1, 1) + randomno;
		String LastName = elib.getDataFromExcel("Integration", 1, 2) + randomno;
		String Tags = elib.getDataFromExcel("Integration", 1, 4);
		String Address = elib.getDataFromExcel("Integration", 1, 6);
		String Contry = elib.getDataFromExcel("Integration", 1, 7);
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.MarketingDropdown();
		utilityclassobject.gettest().log(Status.INFO, "Sales page is displayed");
		hp.contactsDropdown();
		utilityclassobject.gettest().log(Status.INFO, "Contact page is displayed");
		ContactPage cp = new ContactPage(driver);
		cp.CreateNewContact();
		utilityclassobject.gettest().log(Status.INFO, "create new contact page is displayed");
		cp.Firstname(Name);
		cp.lastname(LastName);
		cp.Address(Address);
		cp.Tags(Tags);
		cp.Contry(Contry);
		cp.Submit();
		utilityclassobject.gettest().log(Status.INFO, "Contact is crested successfully");
		String txt = cp.contactinfo();
		Assert.assertTrue(txt.contains(Name));
		utilityclassobject.gettest().log(Status.INFO, "new contcat is verified successfully in contact page");
		SalesPage sp = new SalesPage(driver);
		sp.SalesDropdown();
		utilityclassobject.gettest().log(Status.INFO, "Sales page is displayed");
		hp.contactsDropdown();
		cp.SearchBtn();
		cp.SearchTextField(Name);
		String contact1 = cp.contactinformation();
		Assert.assertTrue(contact1.contains(Name));
		utilityclassobject.gettest().log(Status.INFO,"Contact is present inside markrting module and its verified successfully");

	}

}
