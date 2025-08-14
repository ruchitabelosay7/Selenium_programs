//this is maven project

package com.learn.udemy_prgm1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MyFirstClasss {
	public static void main(String arg[]) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().fullscreen();
	
		driver.get("https://www.google.com");
		String googletitle=driver.getTitle();
		System.out.println("Title of the page is:"+googletitle);
		
		//driver.getPageSource()-->gets the page source code.
		//driver.getWindowHandle()-->gets the unique id of that page
		
		driver.navigate().to("https://www.udemy.com");
		String udemytitle=driver.getTitle();
		System.out.println("Title of the page is:"+udemytitle);
		
		String udemyurl=driver.getCurrentUrl();
		System.out.println("Udemy Url:"+udemyurl);
		driver.navigate().back();
		driver.navigate().refresh();
		driver.navigate().forward();
		Thread.sleep(1000);
		driver.quit(); //quits the whole driver
		//driver.close(); -->close the current window
	}

}
