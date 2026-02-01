package com.tricentis.lohithpom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdatePage {
	@FindBy(xpath = "//input[@class='recipient-email']")
	private WebElement updateEmail;
	@FindBy(xpath = "//input[@value='Update']")
	private WebElement updatebtn;
	@FindBy(xpath = "//p[contains(text(),'added to your')]")
	private WebElement updatepopup;
	@FindBy(xpath = "//a[text()='shopping cart']")
	private WebElement shopping;
	public UpdatePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void update(String recipientEmail)
	{
		updateEmail.clear();
		updateEmail.sendKeys(recipientEmail);
		updatebtn.click();
	}
	public boolean conpop()
	{
		return updatepopup.isDisplayed();
	}
	public void goShopping() {
		shopping.click();
	}

}
