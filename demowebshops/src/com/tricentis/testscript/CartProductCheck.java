package com.tricentis.testscript;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.CartPage;
import com.tricentis.lohithpom.GiftCardProductPage;
import com.tricentis.lohithpom.GiftCardsPage;
import com.tricentis.lohithpom.HomePage;
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class CartProductCheck extends BaseClass{
	@Test
	public void productInCart() throws EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		hp.giftCards();
//		GiftCardsPage gc = new GiftCardsPage(driver);
//		gc.selectFirst();
		GiftCardProductPage gcp = new GiftCardProductPage(driver);
//		String name = f.readExcelData("productPage", 1, 1);
//		String email = f.readExcelData("productPage", 1, 2);
//		String msg = f.readExcelData("productPage", 1, 3);
//		String qty = f.readExcelData("productPage", 1, 4);
		//gcp.addToCart(name, email, msg, qty);
		gcp.goShoppinCart();
//		String e = driver.findElement(By.xpath("(//div[@class='attributes'])[2]")).getText();
//		System.out.println(e);
		CartPage cp = new CartPage(driver);
		String cartProduct = f.readExcelData("cartPage", 1, 0);
		System.out.println(cartProduct);
		boolean product = cp.products(cartProduct);
		assertTrue(product);
		
	}

}
