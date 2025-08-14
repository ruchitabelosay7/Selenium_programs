package com.learn.udemy_prgm1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CSS_Selector {
	public static void main(String arg[]) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Form Authentication")).click();
		driver.findElement(By.cssSelector("input#username")).sendKeys("tomsmith"); //tagname#id value
		driver.findElement(By.cssSelector("input#password")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.cssSelector("button.radius")).click(); //tagname.classname
	}

}
