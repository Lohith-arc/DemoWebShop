package com.tricentis.testscript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.ContactUsPage;
import com.tricentis.lohithpom.HomePage;
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class ContactUs extends BaseClass {
	@Test
	public void contactUs() throws EncryptedDocumentException, IOException
	{
	    HomePage hp = new HomePage(driver);
	    hp.contactUs();
	    ContactUsPage cp = new ContactUsPage(driver);
	   String enquiry = f.readExcelData("contactUs", 1, 0);
	    cp.enquiry(enquiry);
	    String actual = cp.resultMessage();
	    String expected = f.readExcelData("contactUs", 1, 1);
	    Assert.assertEquals(actual, expected,"Not as expected");
	}

}
