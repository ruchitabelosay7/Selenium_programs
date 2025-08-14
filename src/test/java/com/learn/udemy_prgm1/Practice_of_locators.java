package com.learn.udemy_prgm1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice_of_locators {
	public static void main(String arg[]) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.cssSelector("#gb"));
		driver.findElement(By.cssSelector(".gLFyf")).sendKeys("ruchita");//..........//textarea[@class='gLFyf']
		driver.findElement(By.cssSelector("[class=gNO89b]")).click();
		
	}

}
