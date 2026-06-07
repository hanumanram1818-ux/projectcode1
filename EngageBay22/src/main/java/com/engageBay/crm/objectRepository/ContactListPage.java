package com.engageBay.crm.objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactListPage {
	WebDriver driver;
	Actions act;

	public ContactListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//a[contains(@class,'nav-link') and contains(.,'Contacts')]")
	private WebElement contactsDrop;
    @FindBy(xpath = "//a[contains(text(),' Lists')]")
    private WebElement listbtn;
    @FindBy(xpath = "//span[contains(text(),'Create List')]")
    private WebElement createlistbtn;
    @FindBy(xpath = "//input[@placeholder='List Name']")
    private WebElement Listname;
    @FindBy(xpath = "//span[contains(text(),'Save')]")
    private WebElement Savebtn;
    @FindBy(xpath = "(//a[@class='dropdown-item table-more-actions-icon delete'])[2]")
    private WebElement deletebtn;
    @FindBy (xpath = "//ul[@class='dropdown-menu dropdown-menu-end show']/descendant::a[@title='edit']")
    private WebElement editbtn;
    @FindBy(xpath = "//input[@placeholder='Name your list']")
    private WebElement updatedname;
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement Submitbtn;
    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-end show']/descendant::a[@class='dropdown-item table-more-actions-icon delete']")
    private WebElement dltbtn;
    @FindBy(xpath = "//span[contains(text(),'Yes')]")
    private WebElement yesbtn;
    @FindBy(xpath = "//span[contains(text(),'Add Category')]")
    private WebElement addcategory;
    @FindBy(xpath = "//input[@placeholder='Name']")
    private WebElement categoryname;
    @FindBy(xpath = "(//button[@class='btn btn-primary save'])[2]")
    private WebElement Savebutton;
    public WebElement getSabebutton() {
		return Savebutton;
	}
	public WebElement getCategoryname() {
		return categoryname;
	}
	public WebElement getAddcategory() {
		return addcategory;
	}
	public WebElement getYesbtn() {
		return yesbtn;
	}
	public WebElement getDltbtn() {
		return dltbtn;
	}
	public WebElement getSubmitbtn() {
		return Submitbtn;
	}
	public WebElement getUpdatedname() {
		return updatedname;
	}
	public WebElement getEditbtn() {
		return editbtn;
	}
	public WebElement getDeletebtn() {
		return deletebtn;
	}
	public WebElement getSavebtn() {
		return Savebtn;
	}
	public WebElement getListname() {
		return Listname;
	}
	public WebElement getCreatelistbtn() {
		return createlistbtn;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public Actions getAct() {
		return act;
	}
	public WebElement getContactsDrop() {
		return contactsDrop;
	}
	public WebElement getListbtn() {
		return listbtn;
	}
	public void Listbtn()
	{
		//contactsDrop.click();
		act= new Actions(driver);
		act.moveToElement(contactsDrop).perform();;
		act.moveToElement(listbtn).click().perform();
	}
	public void CreateList()
	{
		createlistbtn.click();
	}
	public void ListName(String Lname)
	{
		Listname.sendKeys(Lname);
		Savebtn.click();
		
	}
	public void EditList(String Listname1,String newname) throws InterruptedException
	{
		Thread.sleep(2000);
		WebElement ellipse = driver.findElement(By.xpath("//div[@class='media-body overflow-hidden']/descendant::h6[contains(text(),'"+Listname1+"')]/ancestor::tr/descendant::i[@class='icon bi bi-three-dots']"));
		ellipse.click();
		act= new Actions(driver);
		act.moveToElement(editbtn).click().perform();
		updatedname.clear();
		updatedname.sendKeys(newname);
		Submitbtn.click();
		 
		
	}
	public void DeleteList(String newname) throws InterruptedException
	{
		WebElement ellipse1 = driver.findElement(By.xpath("//div[@class='media-body overflow-hidden']/descendant::h6[contains(text(),'"+newname+"')]/ancestor::tr/descendant::i[@class='icon bi bi-three-dots']"));
		ellipse1.click(); 
		dltbtn.click();
		yesbtn.click();	
	}
	public void Addcategory(String catname) throws InterruptedException
	{
		Thread.sleep(2000);
		addcategory.click();
		categoryname.sendKeys(catname);
		Savebutton.click();
		
	}
	public void Deletecategory(String Catname)
	{
		WebElement ellipse1 = driver.findElement(By.xpath("//div[@class='media-body overflow-hidden']/descendant::h6[contains(text(),'"+Catname+"')]/ancestor::tr/descendant::i[@class='icon bi bi-three-dots']"));
		ellipse1.click(); 
		dltbtn.click();
		yesbtn.click();	
	}
}
