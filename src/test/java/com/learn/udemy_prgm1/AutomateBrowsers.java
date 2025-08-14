package com.learn.udemy_prgm1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomateBrowsers {
	public static void main(String arg[]) {
	/*	WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(); */
		
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
	}

}
