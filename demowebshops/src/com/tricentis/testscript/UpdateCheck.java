package com.tricentis.testscript;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.CartPage;
import com.tricentis.lohithpom.GiftCardProductPage;
import com.tricentis.lohithpom.GiftCardsPage;
import com.tricentis.lohithpom.HomePage;
import com.tricentis.lohithpom.UpdatePage;
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class UpdateCheck extends BaseClass{
	@Test
	public void updateCheck() throws EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		hp.giftCards();
		GiftCardsPage gp = new GiftCardsPage(driver);
		gp.selectFirst();
		GiftCardProductPage gcp = new GiftCardProductPage(driver);
		String name = f.readExcelData("productPage", 1, 1);
		String email = f.readExcelData("productPage", 1, 2);
		String msg = f.readExcelData("productPage", 1, 3);
		String qty = f.readExcelData("productPage", 1, 4);
		gcp.addToCart(name, email, msg, qty);
		 UpdatePage up = new UpdatePage(driver);
		 up.goShopping();
	    CartPage cp = new CartPage(driver);
	    cp.edit();
	    String upemail = f.readExcelData("updatePage", 1, 0);
	    up.update(upemail);
	    boolean confirmupdate = up.conpop();
	    Assert.assertTrue(confirmupdate);
	    Reporter.log("1st level updation check success",true);
	    up.goShopping();
	    boolean cartCheck = cp.emailcheck("updatePage",1,0);
	    Assert.assertTrue(cartCheck);
	    Reporter.log("cart updation check success",true);
	    
	}

}
