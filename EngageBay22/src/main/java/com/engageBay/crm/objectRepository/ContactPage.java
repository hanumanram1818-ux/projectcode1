package com.engageBay.crm.objectRepository;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.engageBay.crm.webdriverutility.webDriverutility;

public class ContactPage {

	WebDriver driver;
	Actions act;

	public ContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//span[contains(text(),'Create New')]")
	private WebElement createnewcontact;
	@FindBy(name="ab-temp-1")
	private WebElement firstname;
	@FindBy(name = "ab-temp-2")
	private WebElement lastname;
	@FindBy(xpath = "//input[@type='email']")
	private WebElement email;
	@FindBy(xpath = "//input[@name='ab-temp-18']")
	private WebElement role;
	@FindBy(xpath = "//input[@name='temp']")
	private WebElement tags;
	@FindBy(id = "id=contactSelectChosenAccount")
	private WebElement company;
	@FindBy(xpath = "//input[@name='address.address']")
	private WebElement address;
	@FindBy(xpath = "//select[@name='address.country']")
	private WebElement countrydropdown;
	@FindBy(xpath = "//select[@name='timezone']")
	private WebElement timezonedropdown;
	@FindBy(xpath = "//div[@href='#']")
	private WebElement refresshbtn;
     @FindBy(xpath = "//span[@class='btn header-item btn-nav-icon']")
     private WebElement searchbtn;
     @FindBy(id = "contactSelectChosenAccount")
     private WebElement searchtxtfield;
     @FindBy(xpath = "//div[@class='media']")
     private WebElement media;
     @FindBy(xpath = "//a[@class='delete delete-icon-view me-3']")
     private WebElement delete;
     @FindBy(xpath = "//span[text()='Yes']")
     private WebElement yesbtn;
     @FindBy(xpath = "//div[@class='subscriber-name-info-panel hover-edit name text-capitalize d-flex ']")
     private WebElement contactdetails;
     @FindBy(xpath = "//span[@class='ellipses row-title']")
     private WebElement contactinfo;
	public WebElement getContactinfo() {
		return contactinfo;
	}
	public WebElement getContactdetails() {
		return contactdetails;
	}
	public WebElement getDelete() {
		return delete;
	}
	public WebElement getMedia() {
		return media;
	}
	public WebElement getSearchtxtfield() {
		return searchtxtfield;
	}
	public WebElement getSearchbtn() {
		return searchbtn;
	}
	public WebElement getRefresshbtn() {
		return refresshbtn;
	}
	public WebElement getRole() {
		return role;
	}
	public WebElement getTags() {
		return tags;
	}
	public WebElement getCompany() {
		return company;
	}
	public WebElement getAddress() {
		return address;
	}
	public WebElement getCountrydropdown() {
		return countrydropdown;
	}
	public WebElement getTimezonedropdown() {
		return timezonedropdown;
	}
	public WebElement getSubmitbutton() {
		return submitbutton;
	}
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	private WebElement submitbutton;

	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getCreatenewcontact() {
		return createnewcontact;
	}
	public WebElement getFirstname() {
		return firstname;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getEmail() {
		return email;
	}
	public void Firstname(String fname)
	{
		firstname.sendKeys(fname);
	}
	public void lastname(String lname)
	{
		lastname.sendKeys(lname);
	}
	public void Email(String emailid)
	{
		
		email.sendKeys(emailid);
		
	}
	public void Role(String rolename)
	{
		role.sendKeys(rolename);
	}
	public void Tags(String tag)
	{
		tags.sendKeys(tag);
	}
	public void Company(String companyname)
	{
		company.sendKeys(companyname);
	}
	public void Address(String addressname)
	{ 
	     act= new Actions(driver);
		act.scrollToElement(address).perform();;
		address.sendKeys(addressname);
	}
	public void Contry(String text)
	{
		act.scrollToElement(countrydropdown).perform();;
		Select s= new Select(countrydropdown);
		s.selectByVisibleText(text);
	}
	public void Timezone(String text1)
	{
		Select s1= new Select(timezonedropdown);
		s1.selectByVisibleText(text1);
	}
	public void Submit()
	{
		act= new Actions(driver);
		act.scrollToElement(submitbutton).perform();;
		submitbutton.click();
	}
	public void CreateNewContact()
	{
		createnewcontact.click();
	}
	public void RefreshBtn()
	{
		refresshbtn.click();
	}
	public void SearchBtn()
	{
		searchbtn.click();
	}
	public void SearchTextField(String name)
	{
		searchtxtfield.sendKeys(name,Keys.ENTER);
	}
    public void clickOnName()
    {
    	media.click();
    }
    public void Deletebtn()
    {
    	delete.click();
    }
    public void Yesbtn()
    {
    	yesbtn.click();
    }
    public String contactinfo()
    {
    	String text = contactdetails.getText();
    	return text;
    }
    public String contactinformation()
    {
    	String txt = contactinfo.getText();
    	return txt;
    }
	
}
