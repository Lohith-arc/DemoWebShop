package com.tricentis.testscript;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.GiftCardsPage;
import com.tricentis.lohithpom.HomePage;
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class SelectMultipleOptionInDisplayPerPage extends BaseClass {
	@Test
	public void selectMultiOption()
	{
		HomePage hp = new HomePage(driver);
		hp.giftCards();
		GiftCardsPage gcp = new GiftCardsPage(driver);
		boolean multi = gcp.multiDisplayPage();
	    assertTrue(multi);
	}

}
