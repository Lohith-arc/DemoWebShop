package com.tricentis.lohithpom;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class GiftCardsPage {
	@FindBy(xpath = "//div[@class='product-item']/descendant::a[contains(text(),'Virtual')]")
	private WebElement firstProduct;
	@FindBy(xpath = "(//div[@class='product-item']/descendant::a[contains(text(),'Virtual')])[2]")
	private WebElement secondProduct;
	@FindBy(xpath = "(//div[@class='product-item']/descendant::a[contains(text(),'Virtual')])[3]")
	private WebElement thirdProduct;
	@FindBy(xpath = "(//div[@class='product-item']/descendant::a[contains(text(),'Virtual')])[4]")
	private WebElement fourthProduct;
	@FindBy(xpath = "//select[@id='products-orderby']")
	private WebElement sortBy;
	@FindBy(xpath = "//span[@class='price actual-price']")
	private List<WebElement> products;
	@FindBy(xpath = "//select[@id='products-pagesize']")
	private WebElement pageSize;
	
	public GiftCardsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void sort(String option)
	{
		Select s = new Select(sortBy);
		s.selectByVisibleText(option);
	}
	public void selectFirst()
	{
		firstProduct.click();
	}
	public void selectSecond()
	{
		secondProduct.click();
	}
	public void selectThird()
	{
		thirdProduct.click();
	}
	public void selectfourth()
	{
		fourthProduct.click();
	}
	public List<Double> noProducts()
	{ List<Double> li = new ArrayList<>();
		for(WebElement pr:products)
		{
			//String priceText = pr.getText();
			//String price = priceText.replaceAll("[^0-9.]","" );
			//li.add(Double.parseDouble(pr.getText().replaceAll("[^0-9.]","")));
			 String price = pr.getText().replaceAll("[^0-9.]", "");
		        li.add(Double.parseDouble(price));
		}
		return li;
		
	}
	public boolean multiDisplayPage()
	{
		Select s = new Select(pageSize);
     	return s.isMultiple();
	}


}
