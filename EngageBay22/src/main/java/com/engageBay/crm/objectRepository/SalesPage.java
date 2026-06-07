package com.engageBay.crm.objectRepository;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.engageBay.crm.webdriverutility.javautility;

public class SalesPage {
	WebDriver driver;
	Actions act;

	public SalesPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//a[@href='#deals']")
	private WebElement dealbtn;
	@FindBy(partialLinkText = "Create New")
	private WebElement createnewbtn;
	@FindBy(xpath = "//input[@placeholder='Deal Name']")
	private WebElement nameTextField;
	@FindBy(xpath = "//input[@placeholder='Deal Amount']")
	private WebElement amountTextField;
	@FindBy(xpath = "//button[@class='btn btn-primary save']")
	private WebElement Savebtn;
	@FindBy(xpath = "//h5[@class='mb-1']")
	private WebElement dealname;
	@FindBy(xpath = "//span[contains(text(),'Sales')]")
	private WebElement salesdropdown;
	@FindBy(xpath = "//span[contains(text(),'Marketing')]")
	private WebElement marketing;
	@FindBy(xpath = "//a[contains(text(),'Tasks')]")
	private WebElement tasks;
	@FindBy(xpath = "//a[@class='btn btn-primary btn-sm']")
	private WebElement createtask;
	@FindBy(xpath = "//input[@placeholder='Task name']")
	private WebElement taskname;
	@FindBy (xpath = "//span[text()='Save']")
	private WebElement tasksavbtn;
	@FindBy(xpath = "//input[@id='closed-date']")
	private WebElement duedate;
	@FindBy(xpath = "//h5[@class='mb-1 name text-capitalize']")
	private WebElement taskinfo;
	@FindBy(xpath = "//select[@name='task_milestone']")
	private WebElement taskstatus;
	@FindBy(xpath = "//div[@class='completed card-header widget-header d-flex align-items-center']/ancestor::div[@class=' grid-column-inner']/descendant::div[@class='widget-list-item-header']")
	private WebElement completedtasklist;
	@FindBy(xpath = "//a[@class='delete me-3']")
	private WebElement deleteicon;
	@FindBy (xpath = "//span[text()='Yes']")
	private WebElement yesbtn;
	@FindBy(xpath = "//button[@aria-label='Close']")
	private WebElement closebtn;
	@FindBy(xpath = "//h5[text()='Completed']/../span[@id='completed_count']")
	private WebElement completedcount;
	@FindBy(id = "TASK_waiting")
	private WebElement waitingplace;
	@FindBy(xpath = "//h5[contains(text(),'Completed')]/ancestor::div[@class='grid-column-inner']")
	private WebElement completedplace;
	@FindBy(xpath = "//a[@href='#deals']")
	private WebElement dealsbtn;

	public WebElement getDealsbtn() {
		return dealsbtn;
	}
	public WebElement getWaitingplace() {
		return waitingplace;
	}
	public WebElement getCompletedplace() {
		return completedplace;
	}
	public WebElement getCompletedcount() {
		return completedcount;
	}
	public WebElement getClosebtn() {
		return closebtn;
	}
	public WebElement getYesbtn() {
		return yesbtn;
	}
	public WebElement getDeleteicon() {
		return deleteicon;
	}
	public WebElement getCompletedtasklist() {
		return completedtasklist;
	}
	public WebElement getTaskstatus() {
		return taskstatus;
	}
	public WebElement getTaskinfo() {
		return taskinfo;
	}
	public WebElement getDuedate() {
		return duedate;
	}
	public WebElement getTasksavbtn() {
		return tasksavbtn;
	}
	public WebElement getTaskname() {
		return taskname;
	}
	public WebElement getCreatetask() {
		return createtask;
	}
	public WebElement getTasks() {
		return tasks;
	}
	public WebElement getSallesdropdown() {
		return salesdropdown;
	}
	public WebElement getMarketing() {
		return marketing;
	}
	public WebElement getDealname() {
		return dealname;
	}
	public WebElement getSavebtn() {
		return Savebtn;
	}
	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	public WebElement getNameTextField() {
		return nameTextField;
	}
	public void setAct(Actions act) {
		this.act = act;
	}
	public void setDealbtn(WebElement dealbtn) {
		this.dealbtn = dealbtn;
	}
	public void setCreatenewbtn(WebElement createnewbtn) {
		this.createnewbtn = createnewbtn;
	}
	public void  Deal()
	{
		dealbtn.click();
	}
	public void CreatnewDeal(String name, String amount)
	{
		createnewbtn.click();
		nameTextField.sendKeys(name);
		amountTextField.sendKeys(amount);
		Savebtn.click();
		}
 
	public WebElement getAmountTextField() {
		return amountTextField;
	}
	public String DealName()
	{
		String txtdeal = dealname.getText();
		return txtdeal;
	}
	public void SalesDropdown()
	{
		act= new Actions(driver);
		salesdropdown.click();
		act.moveToElement(marketing).click().perform();
	}
	public void createNewtask(String name, String Statusname)
	{
		tasks.click();
		createtask.click();
		taskname.sendKeys(name);
		duedate.click();
		javautility jliv= new javautility();
		jliv.getSystemDateYYYYMMDD();
		 Select sel = new Select(taskstatus);
		 sel.selectByVisibleText(Statusname);
		
		tasksavbtn.click();
		
	}
	public String TaskInformation()
	{
		String txt = taskinfo.getText();
		return txt;
	}
	public void moveTasks(String taskname) throws InterruptedException
	{
		tasks.click();
		WebElement NotStarted = driver.findElement(By.xpath("//span[contains(text(),'"+taskname+"')]"));
		WebElement Completed = driver.findElement(By.xpath("//ul[@milestone-name='completed']"));
	
		act= new Actions(driver);
		act.clickAndHold(NotStarted).moveToElement(Completed).release().perform();
		Thread.sleep(2000);
	}
	public void CompletedList() throws InterruptedException
	{
		Thread.sleep(2000);	
		completedtasklist.click();
		deleteicon.click();
		 
		yesbtn.click();
		closebtn.click();
	
	}
	public void moveTasktoWaiting(String taskname)
	{
		WebElement ele1 = driver.findElement(By.xpath("//div[contains(text(),'not_started')]/ancestor::div[@class=' grid-column-inner']/descendant::span[contains(text(),'"+taskname+"')]/ancestor::div[@class='widget-list-item-header']"));
	    act=new Actions(driver);
	    act.clickAndHold(ele1).moveToElement(waitingplace).release().perform();
	   
	}
	public void moveTasktocompleted(String taskname)
	{
		WebElement ele2 = driver.findElement(By.xpath("//h5[contains(text(),'Waiting')]/ancestor::div[@class=' grid-column-inner']/descendant::span[contains(text(),'"+taskname+"')]/ancestor::div[@class='widget-list-item-header']"));
	    act=new Actions(driver);
	    act.dragAndDrop(ele2, completedplace).perform();
	}
	
}
