package com.learn.udemy_prgm1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ID_locator {
	public static void main(String arg[]) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		
		//driver.findElement(By.id("username")).sendKeys("tomsmith");//senkeys() :used to give input
		
	//	driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		
		//driver.findElement(By.className("radius")).click();
		
		driver.findElement(By.name("username")).sendKeys("tomsmith");
		driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.className("radius")).click();
		Thread.sleep(2000);
		driver.quit();
	}

}
