package com.egageay.crm.SystemTest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.fileutility.Excelutility;
import com.engageBay.crm.objectRepository.ContactListPage;
import com.engageBay.crm.objectRepository.ContactPage;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.webdriverutility.javautility;
import com.engageBay.crm.webdriverutility.utilityclassobject;


public class Createcontact_delete_list_delete_category_deleteTest extends Baseclass {

	@Test(groups = {"SystemTest","regressionTest"})
	public void createcotact_list_updattelist_addcategory()
			throws EncryptedDocumentException, IOException, InterruptedException {
		Excelutility elib = new Excelutility();
		javautility jlib = new javautility();
		int randomno = jlib.getRandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "read the script data from excel file");
		String FirstName = elib.getDataFromExcel("System", 1, 1) + randomno;
		String LastName = elib.getDataFromExcel("System", 1, 2) + randomno;
		String Tag = elib.getDataFromExcel("System", 1, 4);
		String Listname = elib.getDataFromExcel("System", 1, 5) + randomno;
		String Newname = elib.getDataFromExcel("System", 1, 6) + randomno;
		String CategoryName = elib.getDataFromExcel("System", 1, 7) + randomno;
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
		ContactListPage clp = new ContactListPage(driver);
		clp.Listbtn();
		clp.CreateList();
		clp.ListName(Listname);
		utilityclassobject.gettest().log(Status.INFO, "Contactlist created successfully");
		Thread.sleep(2000);
		clp.Listbtn();
		String Createdlist = driver.findElement(By.xpath("//div[@class='media-body overflow-hidden']/descendant::h6[contains(text(),'" + Listname + "')]")).getText();
		System.out.println(Createdlist);
		Assert.assertTrue(Createdlist.contains(Listname));
		utilityclassobject.gettest().log(Status.INFO, "Contactlist is verified successfully");
		clp.EditList(Listname, Newname);
		utilityclassobject.gettest().log(Status.INFO, "Contactlist is edited successfully");
		clp.DeleteList(Newname);
		utilityclassobject.gettest().log(Status.INFO, "Contactist is deleted successfully");
		clp.Addcategory(CategoryName);
		utilityclassobject.gettest().log(Status.INFO, "Category is created successfully");
		clp.Deletecategory(CategoryName);
		utilityclassobject.gettest().log(Status.INFO, "Category is deleted successfully");

	}
}
