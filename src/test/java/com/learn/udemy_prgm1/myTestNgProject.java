package com.learn.udemy_prgm1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class myTestNgProject {
	WebDriver driver;
	
	@BeforeTest
	public void Beforetest() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		Thread.sleep(2000);
		System.out.println("Executed before all test");
		
		
	}
	
	@AfterTest
	public void Aftertest() {
		driver.quit();
		System.out.println("Executed after test");
	}
	
	@Test
	public void openbrowser() {
		System.out.println("Lets open the browser");
	}
	
	@Test
	public void signup() {
		System.out.println("Signing up:");
	}
	@Test
	public void login() {
		System.out.println("Login:");
		
	}
	@Test
	public void addtoCart() {
		System.out.println("Item added to cart:");
		
	}
	@Test
	public void logout() {
		System.out.println("Logout:");
		
	}
	
	@Test
	public void closeBrowser() {
		System.out.println("Closing browser");
	}



}
