package com.learn.udemy_prgm1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tagname1 {
	public static void main(String arg[]) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/tables");
		WebElement table=driver.findElement(By.id("table1"));
	List<WebElement> tableRows=table.findElements(By.tagName("tr"));
//	System.out.println(tableRows.size());
//	System.out.println(tableRows.get(0).getText());
//	System.out.println(tableRows.get(1).getText());
//	System.out.println(tableRows.get(2).getText());
//	System.out.println(tableRows.get(3).getText());
//	System.out.println(tableRows.get(4).getText());
	
	for(int i=0;i<tableRows.size();i++) {
		System.out.println(tableRows.get(i).getText());
		
	}
	}

}
