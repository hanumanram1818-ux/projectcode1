package com.engageBay.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatenewPage {

	WebDriver driver;
	Actions act;

	public CreatenewPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@placeholder='Deal Name']")
	private WebElement dealname;
	@FindBy(xpath = "//input[@name='amount']")
	private WebElement amount;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submitbtn;
	@FindBy(xpath = "//select[@name='milestoneActualName']")
	private WebElement milestone;
	@FindBy(xpath = "//input[@name='closed_date']")
	private WebElement closedate;
	@FindBy(xpath = "//h5[@class='mb-1']")
	private WebElement dealheader;
	@FindBy (xpath = "//span[contains(text(),'Add Task')]")
	private WebElement addtask;
	@FindBy(xpath = "//input[@placeholder='Task name']")
	private WebElement taskname;
	@FindBy(id = "closed-date")
	private WebElement taskclosedate;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement Submittask;
	@FindBy(xpath = "//h5[@class='mb-1 name text-capitalize']")
	private WebElement taskheader;
	


	public WebElement getTaskheader() {
		return taskheader;
	}
	public WebElement getTaskclosedate() {
		return taskclosedate;
	}
	public void setTaskclosedate(WebElement taskclosedate) {
		this.taskclosedate = taskclosedate;
	}
	public WebElement getSubmittask() {
		return Submittask;
	}
	public WebElement getAddtask() {
		return addtask;
	}
	public WebElement getDealheader() {
		return dealheader;
	}
	public WebElement getClosedate() {
		return closedate;
	}
	public WebElement getMilestone() {
		return milestone;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public Actions getAct() {
		return act;
	}
	public WebElement getDealname() {
		return dealname;
	}
	public WebElement getAmount() {
		return amount;
	}
	public WebElement getSubmitbtn() {
		return submitbtn;
	}
	public void Deal(String dlname,String milestonename,String dealamount) throws InterruptedException
	{
		Thread.sleep(2000);
		dealname.sendKeys(dlname);
		act= new Actions(driver);
		act.moveToElement(closedate);
		Select s= new Select(milestone);
		s.selectByVisibleText(milestonename);
		amount.sendKeys(dealamount);
		submitbtn.click();
	}
	  public String Dealinfo()
	   {
		   String headertxt = dealheader.getText();
		   return headertxt;
	   }
	  public void AddTask(String TaskName,String date)
	  {
		  act= new Actions(driver);
		  act.moveToElement(addtask).perform();
		  addtask.click();
		  taskname.sendKeys(TaskName);
		  closedate.sendKeys(date);
		  Submittask.click();
	  }
	  public String TaskInfo()
	  {
		  String tskhead = taskheader.getText();
		  return tskhead;
	  }
}
