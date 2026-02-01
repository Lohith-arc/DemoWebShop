package com.tricentis.lohithpom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
	@FindBy(xpath = "//a[text()='Log in']")
	private WebElement loginbtn;
	public DashboardPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void setLogin()
	{
		loginbtn.click();
	}

}
