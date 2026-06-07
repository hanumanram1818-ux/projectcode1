package com.egageBay.crm.SmokeTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.ContactPage;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;



public class CreatecontactTest extends Baseclass {

	@Test(groups = { "smokeTest" })
	public void contactTest() throws EncryptedDocumentException, IOException {
		Excelutility elib = new Excelutility();
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		String FirstName = elib.getDataFromExcel("contacts", 1, 1) + randomno;
		String LastName = elib.getDataFromExcel("contacts", 1, 2) + randomno;
		String Tag = elib.getDataFromExcel("contacts", 1, 4);
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.contactsDropdown();
		utilityclassobject.gettest().log(Status.INFO, "Contact page is displayed");
		ContactPage cp = new ContactPage(driver);
		cp.CreateNewContact();
		cp.Firstname(FirstName);
		cp.lastname(LastName);
		cp.Tags(Tag);
		cp.Submit();
		utilityclassobject.gettest().log(Status.INFO, "contact is created succefully");
		String contactname = cp.contactinfo();
		Assert.assertTrue(contactname.contains(FirstName));
		utilityclassobject.gettest().log(Status.INFO, "Contact is created and verified successfully");
		

	}

	 
}
