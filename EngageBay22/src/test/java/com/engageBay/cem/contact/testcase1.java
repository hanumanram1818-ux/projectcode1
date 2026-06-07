package com.engageBay.cem.contact;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.engageBay.crm.Baseutility.Baseclass;
import com.engageBay.crm.objectRepository.ContactPage;
import com.engageBay.crm.objectRepository.HomePage;
import com.engageBay.crm.webdriverutility.utilityclassobject;



public class testcase1 extends Baseclass{

	
	@Test
	public void cnctest() throws InterruptedException, EncryptedDocumentException, IOException 
	{
		 HomePage hp= new HomePage(driver);
		 hp.contactsDropdown();
			int randomint = jlib.getRandomNumber();
			utilityclassobject.gettest().log(Status.INFO,"read the script dat from excel file");
			String firstName = elib.getDataFromExcel("contacts",1,1)+randomint;
			String lastName = elib.getDataFromExcel("contacts",1,2)+randomint;
			//String email = elib.getDataFromExcel("contacts",1,3);
			String tags = elib.getDataFromExcel("contacts",1,4);
			//String phone = elib.getDataFromExcel("contacts",1,5);
			String address = elib.getDataFromExcel("contacts",1,6);
			System.out.println(firstName);
			ContactPage cp= new ContactPage(driver);
		     cp.CreateNewContact();
			cp.Firstname(firstName);
			cp.lastname(lastName);
			//cp.Email(email);
			cp.Tags(tags);
			cp.Address(address);
			cp.Submit();
			hp.contactsDropdown();
			utilityclassobject.gettest().log(Status.INFO,"Contact is created successfully");
			cp.SearchBtn();
			cp.SearchTextField(firstName);
			cp.clickOnName();
			cp.Deletebtn();
			cp.Yesbtn();
			utilityclassobject.gettest().log(Status.INFO,"Contact is deleted successfully");
			
	}
}
