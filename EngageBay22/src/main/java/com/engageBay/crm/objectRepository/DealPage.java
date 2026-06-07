package com.engageBay.crm.objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DealPage {
	WebDriver driver;
	Actions act;

	public DealPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//span[@data-bs-original-title='Quick Search By Filter']")
	private WebElement serachicon;
	@FindBy(xpath = "//input[@placeholder='Search']")
	private WebElement searchtxtfield;
	@FindBy(xpath = "//a[@class='delete me-3']")
	private WebElement delete;
	@FindBy(xpath = "//span[contains(text(),'Yes')]")
	private WebElement yesbtn;

	public WebElement getDelete() {
		return delete;
	}
	public WebElement getYesbtn() {
		return yesbtn;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public Actions getAct() {
		return act;
	}
	public WebElement getSerachicon() {
		return serachicon;
	}
	public WebElement getSearchtxtfield() {
		return searchtxtfield;
	}
	public void search(String Dealname)
	{
		serachicon.click();
		searchtxtfield.sendKeys(Dealname);
		
	}

	public void clickonDeal(String Dealname)
	{
		 WebElement deal = driver.findElement(By.xpath("//div[contains(text(),'"+Dealname+"')]"));
		 act= new Actions(driver);
		 act.moveToElement(deal).click().perform();
	}
	public void DeleteDeal() throws InterruptedException
	{
		delete.click();
		Thread.sleep(2000);
		yesbtn.click();
	}
	
}
