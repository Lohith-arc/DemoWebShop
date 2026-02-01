package com.tricentis.lohithpom;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.tricentis.generic.BaseClass;

public class LoginPage extends BaseClass{
	@FindBy(xpath = "//input[@id='Email']")
	private WebElement emailtbx;
	@FindBy(xpath = "//input[@id='Password']")
	private WebElement pwdtbx;
	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement loginbtn;
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void loginto() throws IOException
	{
		//String enquiry = f.readExcelData("contactUs", 1, 1);
		String email = f.readCommondata("un");
		String pwd = f.readCommondata("pwd");
		emailtbx.sendKeys(email);
		pwdtbx.sendKeys(pwd);
		loginbtn.click();
	}

}
