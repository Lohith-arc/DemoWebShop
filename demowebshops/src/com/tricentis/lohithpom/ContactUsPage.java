package com.tricentis.lohithpom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {
		@FindBy(id="Enquiry")
		private WebElement msg;
		@FindBy(name="send-email")
		private WebElement submitbtn;
		@FindBy(xpath="//div[@class='result']")
		private WebElement result;
		@FindBy(className = "ico-logout")
		private WebElement logoutbtn;
		public ContactUsPage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		public void enquiry(String value) {
			msg.sendKeys(value);
			submitbtn.click();
		}
		public String resultMessage()
		{
			return result.getText();
		}
		public void logout()
		{
			logoutbtn.click();
		}

}
