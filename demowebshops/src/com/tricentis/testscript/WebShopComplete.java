package com.tricentis.testscript;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.CartPage;
import com.tricentis.lohithpom.GiftCardProductPage;
import com.tricentis.lohithpom.GiftCardsPage;
import com.tricentis.lohithpom.HomePage;
import com.tricentis.lohithpom.UpdatePage;

public class WebShopComplete extends BaseClass{
	@Test(priority = 0)
	public void homeFeatures() throws EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		boolean poll = hp.displayPoll();
		SoftAssert sa = new SoftAssert();
		sa.assertTrue(poll,"poll not displayed");
		try {
		String review = f.readExcelData("homePage", 1, 0);
		hp.setReview(review);
		}
		catch (Exception e) {
			Reporter.log("Already voted",true);
		}
		List<String> results = hp.pollResults();
		Reporter.log(results.toString(),true);
		List<String> tags = hp.tags();
		Reporter.log(tags.toString(),true);
		boolean followUs = hp.disFollowUs();
		sa.assertTrue(followUs,"FollowUs didn't display");
		String socailMedia = f.readExcelData("homePage", 2, 1);
		hp.socialPages(socailMedia);
//		List<String> tag = hp.tags();
//		Reporter.log(tag.toString(),true);
		sa.assertAll();
	}
	@Test(priority = 1)
	public void firstProduct() throws EncryptedDocumentException, IOException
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
	@Test(priority = 2)
	public void addTCart() throws EncryptedDocumentException, IOException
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
	@Test(priority = 3)
	public void cartProductCheck() throws EncryptedDocumentException, IOException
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
	@Test(priority = 4)
	public void qtyCheck() throws EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		hp.giftCards();
		GiftCardsPage gcp = new GiftCardsPage(driver);
		gcp.selectFirst();
		GiftCardProductPage gp = new GiftCardProductPage(driver);
		String name = f.readExcelData("productPage", 1, 0);
		String email = f.readExcelData("productPage", 1, 1);
		String message = f.readExcelData("productPage", 1, 2);
		String qty = f.readExcelData("productPage", 1, 3);
		gp.addToCart(name, email, message, qty);
//	WebElement qyttbx = driver.findElement(By.className("qty-input"));
//	qyttbx.clear();
//	qyttbx.sendKeys("4");
//	driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
//    driver.findElement(By.xpath("//p[contains(text(),'added to your ')]")).click();
   // driver.findElement(By.xpath("//a[text()='shopping cart']")).click();
		gp.goShoppinCart();
  //  String qty1 = driver.findElement(By.xpath("//input[@class='qty-input']")).getAttribute("value");
		CartPage cp = new CartPage(driver);
		String qty1 = cp.getqty();
		
//    if(qty1.equalsIgnoreCase("4"))
//    {
//    	System.out.println("qty given and added are same");
//    }
//    else
//    {
//    	System.out.println("not same");
//    }
		Assert.assertEquals(qty1,qty,"quantity is not same");
		Reporter.log("quantity check success",true);
	}
	
	@Test(priority = 5)
	public void updateProduct() throws EncryptedDocumentException, IOException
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
