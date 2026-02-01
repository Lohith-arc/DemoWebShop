package com.tricentis.lohithpom;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.tricentis.generic.BaseClass;

public class HomePage {
	@FindBy(xpath = "//a[contains(text(),'Cards')]")
	private WebElement giftCard;      
	@FindBy(xpath = "//a[text()='Contact us']")
	private WebElement contactUSLink;
	@FindBy(xpath = "//a[text()='Log out']")
	private WebElement logout;
	@FindBy(xpath = "//p[contains(text(),'added to your ')]")
	private WebElement notificationBar;
	@FindBy(xpath = "//div[@class='poll']")
	private WebElement communityPoll;
	@FindBy(xpath = "//input[@type='radio']/following-sibling::label")
	private List<WebElement> review;
	@FindBy(xpath = "//input[@value='Vote']")
	private WebElement votebtn;
	@FindBy(xpath = "//ul[@class='poll-results']/child::li")
	private List<WebElement> pollResult;
	@FindBy(xpath = "//div[contains(@class,'block-popular-tags')]/descendant::a")
	private List<WebElement> popuplarTags;
	@FindBy(xpath = "//div[@class='column follow-us']/descendant::a")
	private List<WebElement> followUs;
	@FindBy(xpath = "//div[@class='column follow-us']")
	private WebElement disFollow;
	 
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void giftCards()
	{
		giftCard.click();
	}
	public void contactUs()
	{
		contactUSLink.click();
	}
	public void setLogout()
	{
		logout.click();
	}
//	public boolean isLogoutDisplayed() {
//	    try {
//	        return logout.isDisplayed();
//	    } catch (Exception e) {
//	        return false;
//	    }
//	}
	public void waitAndLogout(WebDriver driver) {
	  WebDriverWait  wait = new WebDriverWait(driver,Duration.ofSeconds(5));

	    try {
	        wait.until(ExpectedConditions.invisibilityOf(notificationBar));
	    } catch (Exception e) {
	       
	    }

	    wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
	}
	public boolean displayPoll()
	{
		return communityPoll.isDisplayed();
	}
	public void setReview(String option) {
		try
		{
		for(WebElement r:review)
		{
			if(r.getText().equals(option))
			{
				r.click();
				break;
			}
		}
		votebtn.click();
		}
		finally
		{
			
		}
	}
	public List<String> pollResults()
	{
		List<String> li = new ArrayList<>();
		for(WebElement results:pollResult)
		{
			li.add(results.getText());
		}
		return li;
	}
	public List<String> tags()
	{
		List<String> lis = new ArrayList<>();
		 Iterator<WebElement> li = popuplarTags.iterator();
		 while(li.hasNext())
		 {
			 WebElement tag = li.next();
			 lis.add(tag.getText());
		 }
		 return lis;
	}
	public void socialPages(String social)
	{
		for(WebElement us:followUs)
		{
			if(us.getText().equals(social))
			{
				us.click();
			}
		}
	}
	public boolean disFollowUs()
	{
		return disFollow.isDisplayed();
	}

}
