package com.engageBay.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.engageBay.crm.webdriverutility.webDriverutility;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
        @FindBy(xpath = "//input[@type='email']")
		private WebElement emailTextflied;
        @FindBy(id="password-field")
		private WebElement passwordText;

		public WebDriver getDriver() {
			return driver;
		}
		public WebElement getEmailTextflied() {
			return emailTextflied;
		}
		@FindBy(id="password-field")
		private WebElement passwordTextfield;
		@FindBy(xpath = "//button[@type='submit']")
		private WebElement submitbutton;

		public WebElement getPasswordText() {
			return passwordText;
		}
		public WebElement getPasswordTextfield() {
			return passwordTextfield;
		}
		public WebElement getSubmitbutton() {
			return submitbutton;
		}
		public void getloginToapp(String usernames, String passwords) 
		{
			driver.manage().window().maximize();
			emailTextflied.sendKeys(usernames);
			passwordTextfield.sendKeys(passwords);
			webDriverutility  wlib= new webDriverutility();
			wlib.waitForElementPresent(driver, submitbutton);
			submitbutton.click();
		}
}
