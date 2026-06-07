package com.engageBay.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.engageBay.crm.webdriverutility.webDriverutility;

public class CalendarPage {
	WebDriver driver;
	Actions act;

	public CalendarPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//div[@class='navbar-collapse navbar-on-category d-none d-xl-block']/descendant::a[@href='#calendar']")
	private WebElement calendar;
	@FindBy(xpath = "//label[contains(text(),' Engagebay Tasks ')]/ancestor::label/descendant::span[@class='me-2']")
	private WebElement engagebaytaskcheckbox;
	@FindBy(xpath = "//a[contains(text(),'New Event')]")
	private WebElement newevent;
	@FindBy(xpath = "//input[@placeholder='Event name']")
	private WebElement eventname;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement savebtn;
	@FindBy(xpath = "//input[@id='start_time']")
	private WebElement starttime;
	@FindBy(xpath = "//input[@id='end_time']")
	private WebElement endtime;
	@FindBy(xpath = "//button[@class='btn btn-danger delete']")
	private WebElement cancelbtn;
	@FindBy(xpath = "//button[@id='confirm-delete-model']")
	private WebElement yesbtn;

	public WebElement getYesbtn() {
		return yesbtn;
	}
	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	public WebElement getStarttime() {
		return starttime;
	}
	public WebElement getEndtime() {
		return endtime;
	}
	public WebElement getNewevent() {
		return newevent;
	}
	public WebElement getEventname() {
		return eventname;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public Actions getAct() {
		return act;
	}
	public WebElement getCalendar() {
		return calendar;
	}
	public WebElement getEngagebaytaskcheckbox() {
		return engagebaytaskcheckbox;
	}
	public void Calendar() throws InterruptedException
	{
		 Thread.sleep(6000);
		calendar.click();
	}
	public void TaskCheckBox()
    {
		engagebaytaskcheckbox.click();
    }
	public void newEvent(String EventName,String stime, String etime)
	{
		newevent.click();
		eventname.sendKeys(EventName);
		starttime.clear();
		starttime.sendKeys(stime);
		endtime.clear();
		endtime.sendKeys(etime);
		savebtn.click();
	}
}
