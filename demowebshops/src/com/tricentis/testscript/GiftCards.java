package com.tricentis.testscript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.HomePage;

@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class GiftCards extends BaseClass{
	@Test
	public void verifyGiftCards() throws EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		hp.giftCards();
		String title = driver.getTitle();
		SoftAssert sa = new SoftAssert();
		String expectedTitle = f.readExcelData("giftCardsPage", 1, 2);
		boolean isValid = title.contains(expectedTitle);
		sa.assertTrue(isValid,"Navigation to GiftCards has failed");
		if(isValid)
		{
			Reporter.log("Navigated to Gift Cards page",true);
		}
		sa.assertAll();
	}

}
