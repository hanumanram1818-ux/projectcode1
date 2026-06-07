package com.egageBay.crm.SmokeTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.EmailTemplate;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;


public class CreateTemplateTest  extends Baseclass {
	@Test(groups = { "smokeTest" })
	public void createTemplate() throws EncryptedDocumentException, IOException, InterruptedException {
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		Excelutility elib = new Excelutility();
		String name = elib.getDataFromExcel("templates", 1, 1) + randomno;
		String subject = elib.getDataFromExcel("templates", 1, 2) + randomno;
		HomePage hp = new HomePage(driver);
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		hp.TemplatesDropdown();
		EmailTemplate et = new EmailTemplate(driver);
		utilityclassobject.gettest().log(Status.INFO, "Email template page is displayed");
		et.craetenewbtn();
		et.Firsttemplate();
		et.Name(name);
		et.Entersubject(subject);
		utilityclassobject.gettest().log(Status.INFO, "template is created");
		et.search(name);
		String txt = et.templ();
		Assert.assertTrue(txt.contains(name));
		utilityclassobject.gettest().log(Status.INFO, "Template is verified successfully");

	}
}
