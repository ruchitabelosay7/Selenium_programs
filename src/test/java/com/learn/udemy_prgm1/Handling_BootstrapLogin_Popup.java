package com.learn.udemy_prgm1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Handling_BootstrapLogin_Popup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.goibibo.com/");
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(30));

		driver.findElement(By.xpath("//li[text()='Login / Signup']")).click();
		driver.findElement(By.xpath("//input[@name='phone']")).sendKeys("9898766554");
		
	}

}
