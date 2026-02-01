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
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class productqtyCheck extends BaseClass {
	@Test
	public void qtyCheck() throws EncryptedDocumentException, IOException
	{
//	driver.findElement(By.linkText("Gift Cards")).click();
//	driver.findElement(By.xpath("//div[@class='product-item']/descendant::a[contains(text(),'Virtual')]")).click();
//	driver.findElement(By.className("recipient-name")).sendKeys("Lohith");
//	driver.findElement(By.className("recipient-email")).sendKeys("lohi@gmail.com");
//	driver.findElement(By.className("message")).sendKeys("Happy birthday");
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
}