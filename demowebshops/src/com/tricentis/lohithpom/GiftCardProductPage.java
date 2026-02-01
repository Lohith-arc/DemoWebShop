package com.tricentis.lohithpom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GiftCardProductPage {
	@FindBy(xpath = "//a[@class='ico-cart']")
	private WebElement shoppingCartbtn;
	@FindBy(xpath = "//a[@class='ico-wishlist']")
	private WebElement wishListbtn;
	@FindBy(xpath = "//input[@Class='recipient-name']")
	private WebElement recipientNametbx;
	@FindBy(xpath = "//input[@Class='recipient-email']")
	private WebElement recipientEmailtbx;
	@FindBy(xpath = "//textarea[@Class='message']")
	private WebElement msgtbx;
	@FindBy(xpath = "//input[@Class='qty-input']")
	private WebElement qtytbx;
	@FindBy(xpath = "//input[@value='Add to cart']")
	private WebElement addToCartbtn;
	@FindBy(xpath = "//p[contains(text(),'added to your ')]")
	private WebElement productConfirmPop;
	@FindBy(xpath = "//h1[@itemprop='name']")
	private WebElement productName;
	public GiftCardProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void addToCart(String recipientName,String recipientEmail,String msg,String qty)
	{
		recipientNametbx.sendKeys(recipientName);
		recipientEmailtbx.sendKeys(recipientEmail);
		msgtbx.sendKeys(msg);
		qtytbx.clear();
		qtytbx.sendKeys(qty);
		addToCartbtn.click();
	}
	public void goShoppinCart()
	{
		shoppingCartbtn.click();
	}
	public void goWishList() {
		wishListbtn.click();
	}
	public boolean confirmMsg()
	{
		  boolean confirm = productConfirmPop.isDisplayed();
		  return confirm;
//		Assert.assertTrue(productConfirmPop,"Not added to cart");
//		if(productConfirmPop)
//		{,
//			Reporter.log("Product added to cart",true);
	}
	public String getProdName()
	{
		return productName.getText();
	}
	
	

}
