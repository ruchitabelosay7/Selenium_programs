package com.learn.udemy_prgm1;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import library.Utility;

public class Screenshot {
	@Test
	public void Screenshot() throws IOException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
//		driver.findElement(By.cssSelector("#email")).sendKeys("ruchitabelosay2002@gmail.com");
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File source=ts.getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(source,new File("./Screenshot/facebook.png"));
//		System.out.println("Screenshot taken");
		Utility.captureScreenshot(driver,"Browser started");
		Utility.captureScreenshot(driver,"TypeUName");
		driver.quit();
		
	}

}
