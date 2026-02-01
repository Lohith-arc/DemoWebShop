package com.tricentis.testscript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.GiftCardProductPage;
import com.tricentis.lohithpom.GiftCardsPage;
import com.tricentis.lohithpom.HomePage;
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class AddToCart extends BaseClass {
	@Test
	public void addToCart() throws EncryptedDocumentException, IOException 
	{
		HomePage hp = new HomePage(driver);
		hp.giftCards();
		GiftCardsPage gc = new GiftCardsPage(driver);
		gc.selectFirst();
		GiftCardProductPage gcp = new GiftCardProductPage(driver);
		//gcp.addToCart("Lohith", "lohi@gmail.com", "product details please", "2");
		String name = f.readExcelData("productPage", 1, 1);
		String email = f.readExcelData("productPage", 1, 2);
		String msg = f.readExcelData("productPage", 1, 3);
		String qty = f.readExcelData("productPage", 1, 4);
		gcp.addToCart(name, email, msg, qty);
		boolean confirm = gcp.confirmMsg();
		Assert.assertTrue(confirm,"Not added to cart");
		if(confirm)
		{
			Reporter.log("Product added to cart",true);
		}
	}

}
