package com.learn.udemy_prgm1;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown {
	@Test
	public static void main(String arg[]) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement month_dd= driver.findElement(By.id("month"));
		Select se=new Select(month_dd);
		
		
		se.selectByIndex(7);
		Thread.sleep(2000);
		
		se.selectByValue("11");
		Thread.sleep(2000);
		
		se.selectByVisibleText("Sep");
		Thread.sleep(2000);
	
	
	
	}

}
