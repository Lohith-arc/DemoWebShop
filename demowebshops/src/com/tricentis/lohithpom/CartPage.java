package com.tricentis.lohithpom;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.tricentis.generic.BaseClass;

public class CartPage extends BaseClass {
	@FindBy(xpath = "//span[contains(text(),'Qty')]/following-sibling::input")
	private WebElement qty;
	@FindBy(xpath = "//input[@name='updatecart']")
	private WebElement update;
	@FindBy(xpath = "//a[@class='product-name']")
	private List<WebElement> cartProducts;
	@FindBy(xpath = "//td[@class='product']/child::div[@class='attributes']")
	private WebElement recipientemail;
	@FindBy(xpath = "//a[text()='Edit']")
	private WebElement editDetail;
	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void giveQty() throws EncryptedDocumentException, IOException
	{ 
		qty.clear();
		String qtys = f.readExcelData("contactUs", 1, 4);
		qty.sendKeys(qtys);
		update.click();
	}
	public String getqty()
	{
		String totalqty = qty.getAttribute("value");
		return totalqty;
	}
	public boolean products(String productName)
	{
		//List<String> li = new ArrayList<>();
		for(WebElement cp:cartProducts)
		{
			if(cp.getText().equalsIgnoreCase(productName))
			{
			return true;
			}
		}
//		for(int i=0;i<li.size();i++)
//		{
//			String product = li.get(i);
//			if(product.equalsIgnoreCase(productName))
//			{
//				return true;
//			}
//		}
		return false;
	}
//	public boolean emailcheck() throws EncryptedDocumentException, IOException
//	{
//		String actualemail = f.readExcelData("productPage", 1, 2);
//		String email = recipientemail.getText();
//		if(email.contains(actualemail))
//		{
//			return true;
//		}
//		return false;
//	}
	public boolean emailcheck(String sheetName,int row,int column) throws EncryptedDocumentException, IOException {
		String actualemail = f.readExcelData(sheetName, row, column);
		String email = recipientemail.getText();
		if(email.contains(actualemail))
		{
			return true;
		}
		return false;
	}
	public void edit()
	{
		editDetail.click();
	}
	

}
