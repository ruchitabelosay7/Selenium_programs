package my_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Iframe_2 {
	
	@Test
	public void iframe() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("file:///D:/ST/test.html");
		driver.switchTo().frame(2);
	 
		driver.findElement(By.cssSelector(".user-name")).sendKeys("Ruchita");
		
		Thread.sleep(5000);
		
		
		
//		driver.switchTo().frame("w3c");
//		driver.findElement(By.className("navbar-toggle")).click();
//		driver.switchTo().defaultContent();

		
	}

}
