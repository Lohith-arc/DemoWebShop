package com.tricentis.testscript;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.GiftCardsPage;
import com.tricentis.lohithpom.HomePage;
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class ProductsLowToHigh extends BaseClass {
	@Test
	public void verifySort() throws EncryptedDocumentException, IOException
	{
		//driver.findElement(By.linkText("Gift Cards")).click();
		HomePage hp = new HomePage(driver);
		hp.giftCards();
//		WebElement sortBy = driver.findElement(By.id("products-orderby"));
//		Select s = new Select(sortBy);
//		s.selectByVisibleText("Price: High to Low");
		String sort = f.readExcelData("giftCardsPage", 1, 0);
		GiftCardsPage gcp = new GiftCardsPage(driver);
		gcp.sort(sort);
//		List<Double> li = new ArrayList<>();
//		List<WebElement> price = driver.findElements(By.xpath("//span[@class='price actual-price']"));
//		for(WebElement pr:price)
//		{
//			String priceText = pr.getText().replaceAll("[^0-9.]", "");
//			double prices = Double.parseDouble(priceText);
//            li.add(prices);
//		}
		List<Double> li = gcp.noProducts();
		Reporter.log(li.toString(),true);
		boolean ascending = true;
		for(int i=0;i<li.size()-1;i++)
		{
			if(li.get(i)>li.get(i+1))
			{
			   ascending=false;
			   break;
			}
		}
		if(ascending)
		{
			Reporter.log("products are sorted in low to high",true);
		}
		else
		{
			Assert.fail();

		}
		
	}

}
