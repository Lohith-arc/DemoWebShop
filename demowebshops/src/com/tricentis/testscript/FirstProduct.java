package com.tricentis.testscript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.GiftCardsPage;
import com.tricentis.lohithpom.HomePage;

@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class FirstProduct extends BaseClass {
	@Test
	public void selectFirstProduct() throws EncryptedDocumentException, IOException
	{
		//driver.findElement(By.linkText("Gift Cards")).click();
		HomePage hp = new HomePage(driver);
		hp.giftCards();
	//	driver.findElement(By.xpath("//div[@class='product-item']/descendant::a[contains(text(),'Virtual')])[2]")).click();
		GiftCardsPage gp= new GiftCardsPage(driver);
		gp.selectFirst();
		String title = driver.getTitle();
		SoftAssert sa = new SoftAssert();
		String firstProduct = f.readExcelData("giftCardsPage", 1, 1);
		boolean isValid = title.equals(firstProduct);
		sa.assertTrue(isValid,"navigation failed");
		if(isValid)
		{
			Reporter.log("1st product selected",true);
		}
		
		sa.assertAll();
	}

}
