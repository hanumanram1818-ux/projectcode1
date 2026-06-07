package com.engageBay.crm.IntegrationTest;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.EmailTemplate;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;


public class Sendmail extends Baseclass {

	@Test(groups = {"IntegrationTest","regressionTest"})
	public void sendmailandcheckinActivity() throws EncryptedDocumentException, IOException, InterruptedException {
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		Excelutility elib = new Excelutility();
		String name = elib.getDataFromExcel("Integration", 6, 1) + randomno;
		String subject = elib.getDataFromExcel("Integration", 6, 2) + randomno;
		String mailid = elib.getDataFromExcel("Integration", 6, 3);
		HomePage hp = new HomePage(driver);
		utilityclassobject.gettest().log(Status.INFO, "Home page is displayed");
		hp.TemplatesDropdown();
		EmailTemplate et = new EmailTemplate(driver);
		utilityclassobject.gettest().log(Status.INFO, "Email template page is displayed");
		et.craetenewbtn();
		et.Firsttemplate();
		et.Name(name);
		Thread.sleep(2000);;
		et.Entersubject1(subject, mailid);
		Thread.sleep(2000);
		utilityclassobject.gettest().log(Status.INFO, "template is created and mail sent successfully");
		et.Activities();
		utilityclassobject.gettest().log(Status.INFO, "mail sent verified in activity");
	}
}
