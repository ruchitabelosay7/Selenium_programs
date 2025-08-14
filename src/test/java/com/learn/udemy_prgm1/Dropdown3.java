package com.learn.udemy_prgm1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.asserts.Assertion;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown3 {
	public static void main(String arg[]) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		
		WebElement ele1=driver.findElement(By.id("month"));
		Select sel1=new Select(ele1);
		List <WebElement>month=sel1.getOptions(); //returns the complete list of webelements

		for(WebElement e:month) {
			System.out.println(e.getText());
		}
		
		List<String> expected=Arrays.asList("Jan","Feb","Mar"); 
		
		
		System.out.println("The month are:"+expected);
		
		

			
		

	
		}
		
		
	}


