package com.learn.udemy_prgm1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.Assertion;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Verify_error_message {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("http://gmail.com");
		driver.findElement(By.cssSelector(".VfPpkd-vQzf8d")).click();
		//Thread.sleep(3000);
		String actual_error=driver.findElement(By.cssSelector(".i8")).getText();
		String expected_error="Please enter your email.";
		
		//Type1
		Assert.assertEquals(actual_error, expected_error);
		
		//Type2
		Assert.assertTrue(actual_error.contains("Please enter your email"));
	}

}
