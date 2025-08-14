package com.learn.udemy_prgm1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown2 {
	public static void main(String arg[]) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		
		WebElement ele1=driver.findElement(By.name("birthday_month"));
		Select sel1=new Select(ele1);
		sel1.selectByValue("1");  
		//sel1.selectByValue("2");
		WebElement selected_value=sel1.getFirstSelectedOption();  //This fetches the currently selected option
		System.out.println(selected_value.getText());

		
		
		
	}

}
