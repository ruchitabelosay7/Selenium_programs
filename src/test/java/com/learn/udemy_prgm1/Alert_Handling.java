package com.learn.udemy_prgm1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alert_Handling {
	
	@Test
	public void Alert() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.findElement(By.cssSelector(".btn-danger")).click();
		
//		Alert al=driver.switchTo().alert();
//		Thread.sleep(2000);
//		al.accept();
//		
	String actualtext=	driver.switchTo().alert().getText();
	driver.switchTo().alert().accept();
	String expectedtext="Hello";
	Assert.assertEquals(actualtext,expectedtext);
		
	
		
	}

}
