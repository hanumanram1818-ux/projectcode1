package com.engageBay.crm.objectRepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory; 
public class EmailTemplate {
	WebDriver driver;
	Actions act;

	public EmailTemplate(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//span[text()='Create New']")
	private WebElement createnew;
	@FindBy(xpath = "//a[text()='Select']")
	private WebElement select;
	@FindBy(id="email_template_name")
	private WebElement nametextfield;
	@FindBy(xpath = "//span[text()='Save']")
	private WebElement save;
	@FindBy(xpath = "//span[@title='Back']")
	private WebElement back;
	@FindBy(xpath = "//div[@class='et-preview-overlay overlay']")
	private WebElement templateFirst;
	@FindBy(xpath = "(//input[@type='text'])[3]")
	private WebElement subject;
	@FindBy(xpath = "//span[@class='back-circle']")
	private WebElement backbutton;
	@FindBy(xpath = "//iframe[contains(@src,'email-builder2/builder-new.jsp')]")
	private WebElement frame;
	@FindBy(xpath = "//input[@placeholder='Search by template name']")
	private WebElement searchtextfield;
	@FindBy(xpath = "//span[@class='text-truncate user-info']")
	private WebElement templatename;
	@FindBy(xpath = "//button[text()='Send Test']")
	private WebElement sendTest;
	@FindBy(xpath = "//input[@placeholder='Enter Contact Name or Email']")
	private WebElement mail;
	@FindBy(xpath = "//span[text()='Send']")
	private WebElement sendbtn;
	@FindBy(xpath = "(//a[@class='nav-link'])[8]")
	private WebElement ellipse;
	@FindBy(xpath = "//a[text()=' Activities']")
	private WebElement activities;

	public WebElement getEllipse() {
		return ellipse;
	}
	public WebElement getActivities() {
		return activities;
	}
	public WebElement getSendTest() {
		return sendTest;
	}
	public WebElement getMail() {
		return mail;
	}
	public WebElement getTemplatename() {
		return templatename;
	}
	public WebElement getSearchtextfield() {
		return searchtextfield;
	}
	public WebElement getFrame() {
		return frame;
	}
	public WebElement getBackbutton() {
		return backbutton;
	}
	public WebElement getSubject() {
		return subject;
	}
	public WebElement getTemplateFirst() {
		return templateFirst;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public Actions getAct() {
		return act;
	}
	public WebElement getCreatenew() {
		return createnew;
	}
	public WebElement getSelect() {
		return select;
	}
	public WebElement getNametextfield() {
		return nametextfield;
	}
	public WebElement getSave() {
		return save;
	}
	public WebElement getBack() {
		return back;
	}
	public void craetenewbtn()
	{
		createnew.click();
	}
	public void Selecttemp()
	{
		select.click();
	}
	public void Name(String name)
	{
		nametextfield.clear();
		nametextfield.sendKeys(name);
		 
	}
	public void Firsttemplate()
	{
		templateFirst.click();
	}
	public void Entersubject(String sub)
	{
		
	subject.sendKeys(sub);
	save.click(); 
	driver.switchTo().frame(frame);
	back.click();
	driver.switchTo().alert().accept();
	driver.switchTo().parentFrame();
	 
	}
	public void Entersubject1(String sub,String mailid) throws InterruptedException
	{
		
	subject.sendKeys(sub);
	save.click(); 
	driver.switchTo().frame(frame);
	sendTest.click();
	driver.switchTo().parentFrame();
	mail.sendKeys(mailid);
	sendbtn.click();
	Thread.sleep(2000);
	driver.switchTo().frame(frame);
	back.click();
	driver.switchTo().alert().accept();
	driver.switchTo().parentFrame();
	 
	}
	public WebElement getSendbtn() {
		return sendbtn;
	}
	public void search(String name)
	{
		searchtextfield.sendKeys(name);
		
	}
	public void Activities()
	{
		ellipse.click();
		activities.click();
	}
	public String templ()
	{
		String temp = templatename.getText();
		return temp;
	}
}
