package com.engageBay.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ServicePage {
	WebDriver driver;
	Actions act;

	public ServicePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id = "dropdownMenuLink")
	private WebElement Servicedropdown;
	@FindBy(xpath = "//span[contains(text(),'Sales')]")
	private WebElement salesbtn;

	public WebDriver getDriver() {
		return driver;
	}
	public Actions getAct() {
		return act;
	}
	public WebElement getServicedropdown() {
		return Servicedropdown;
	}
	public WebElement getSalesbtn() {
		return salesbtn;
	}
	public void ServiveDropDown()
	{
		Servicedropdown.click();
		act= new Actions(driver);
		act.moveToElement(salesbtn).click().perform();
	}
}
