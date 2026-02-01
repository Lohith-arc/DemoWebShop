package com.tricentis.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.tricentis.lohithpom.DashboardPage;
import com.tricentis.lohithpom.HomePage;



public class BaseClass {
	public static WebDriver driver;
	public static WebDriverWait wait;
	public FileLib f = new FileLib();
	@BeforeTest
	public void launchBrowser() throws IOException
	{
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--incognito");
		driver=new ChromeDriver(op);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.get("https://demowebshop.tricentis.com/");
	    String url = f.readCommondata("url");
	    driver.get(url);
	}
	@BeforeMethod
	public void login() throws IOException{
		DashboardPage d = new DashboardPage(driver);
		d.setLogin();
		com.tricentis.lohithpom.LoginPage l = new com.tricentis.lohithpom.LoginPage(driver);
		l.loginto();
		//		driver.findElement(By.className("ico-login")).click();
//		driver.findElement(By.id("Email")).sendKeys("group03@gmail.com");
//		driver.findElement(By.id("Password")).sendKeys("12345678");
//		driver.findElement(By.className("login-button")).click();
	}
	@AfterMethod
	public void logout()
	{
		HomePage hp = new HomePage(driver);
		hp.waitAndLogout(driver);
	
	}
	@AfterTest
	public void closeBrowser()
	{
		 driver.quit();
	}

}
