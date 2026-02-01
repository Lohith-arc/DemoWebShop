package com.tricentis.testscript;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.tricentis.generic.BaseClass;
import com.tricentis.lohithpom.HomePage;
@Listeners(com.tricentis.generic.ListenerImplementation.class)
public class HomeFeature extends BaseClass{
	@Test
	public void homePageCheck() throws EncryptedDocumentException, IOException, InterruptedException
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

}
