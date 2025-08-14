package com.learn.udemy_prgm1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class radiobutton_checkbox1 {
	public static void main(String arg[]) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-automate-radio-button-in.html");
		driver.findElement(By.xpath("//input[@id='java']")).click();
		Boolean isselected=driver.findElement(By.xpath("//input[@id='java']")).isSelected();
		System.out.println(isselected);
		driver.findElement(By.xpath("//input[@id='c#']")).click();
		driver.findElement(By.xpath("//input[@id='python']")).click();
		driver.findElement(By.xpath("//input[@id='ruby']")).click();
		driver.findElement(By.xpath("//input[@id='sing']")).click();
		driver.findElement(By.xpath("//input[@id='code']")).click();
	
		Thread.sleep(3000);

}
}