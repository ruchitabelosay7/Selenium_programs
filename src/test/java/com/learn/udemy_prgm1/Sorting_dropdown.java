package com.learn.udemy_prgm1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sorting_dropdown {
	public static void main(String arg[]) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2019/01/dropdown-demo-for-selenium.html"); 
		//Collection is interface,
		//Select class is used to interact with <select> tag.
		Select tools=new Select(driver.findElement(By.id("tools1")));
		List actualList=new ArrayList();
		
		
		List<WebElement> mytools=tools.getOptions();
		
		for(WebElement ele:mytools) {
			String data=ele.getText();
			actualList.add(data);
		}
		
		List temp=new ArrayList();
		temp.addAll(actualList);
		Collections.sort(temp); //sort in asc order
	Assert.assertTrue(actualList.equals(temp));
}
}
