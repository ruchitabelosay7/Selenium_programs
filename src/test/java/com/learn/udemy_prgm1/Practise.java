package com.learn.udemy_prgm1;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Practise {

	@Test
	public  void Test(){
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-automate-radio-button-in.html");
		//String actual=driver.getPageSource();
		//String expected="Selenium Practise: How to automate radio button in Selenium Webdriver";
		//Assert.assertTrue(actual.contains("Selenium Practise:  to automate radio button in Selenium Webdriver"));
		String actual=driver.getTitle();
		String expected="Hello";
		Assert.assertEquals(actual,expected);


	}

}
