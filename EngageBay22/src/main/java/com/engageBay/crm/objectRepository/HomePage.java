package com.engageBay.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.engageBay.crm.webdriverutility.webDriverutility;

public class HomePage {
	WebDriver driver;
	

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	public Actions act;
	public webDriverutility wlib= new webDriverutility();
	
	@FindBy(xpath = "//a[contains(@class,'nav-link') and contains(.,'Contacts')]")
	private WebElement contactsDrop;

	@FindBy(xpath = "//a[contains(text(),'Contacts')]")
	private WebElement contactbtn;
	@FindBy(xpath = "//img[@class='avatar-img user-img']")
	private WebElement imgicon;
	@FindBy(xpath = "//span[text()='Logout']")
	private WebElement logout;
	@FindBy(xpath = "(//a[@class='nav-link'])[6]")
	private WebElement templates;
	@FindBy(xpath = "//a[@href='#email-templates']")
	private WebElement emailTemplate;
	@FindBy(xpath =  "//span[contains(text(),'Marketing')]")
	private WebElement marketingDD;
	@FindBy(xpath = "//span[contains(text(),'Sales')]")
	private WebElement Salesbtn;
	@FindBy(xpath = "//span[contains(text(),'Service')]")
	private WebElement service;
	@FindBy(xpath = "//span[@data-bs-original-title='Create New'] ")
	private WebElement createnew;
	@FindBy(xpath = "//span[contains(text(),'Add Deal')]")
	private WebElement adddeal;
	
	

	public WebElement getCreatenew() {
		return createnew;
	}

	public WebElement getAdddeal() {
		return adddeal;
	}

	public WebElement getService() {
		return service;
	}

	public WebElement getSalesbtn() {
		return Salesbtn;
	}

	public WebElement getMarketingDD() {
		return marketingDD;
	}

	public WebElement getEmailTemplate() {
		return emailTemplate;
	}

	public WebElement getTemplates() {
		return templates;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getImgicon() {
		return imgicon;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getContactsDropdown() {
		return contactsDrop;
	}

	public WebElement getContactbtn() {
		return contactbtn;
	}

   public void contactsDropdown() 
   {
	   
	   act= new Actions(driver);
	   act.moveToElement(contactsDrop).perform();
	   contactbtn.click();
   }
   public void ImageIcom() throws InterruptedException
   {
	   Thread.sleep(2000);
	   imgicon.click();
   }
   public void Logout()
   {
	   logout.click();
   }
   public void TemplatesDropdown()
   {
	   Actions act= new Actions(driver);
	   act.moveToElement(templates).perform();
	   act.moveToElement(emailTemplate).click().perform();
   }
   public void MarketingDropdown()
   {
	   act= new Actions(driver);
	  act.moveToElement(marketingDD).perform();
	  marketingDD.click();
	  act.moveToElement(Salesbtn).perform();
	  Salesbtn.click();
   }
   public void Service()
   {
	   marketingDD.click();
	   act= new Actions(driver);
	   act.moveToElement(service).click().perform();
   }
   public void CreateNew()
   {
	   createnew.click();
   }
   public void AddDeal()
   {
	   adddeal.click();
   }
 
   
}
