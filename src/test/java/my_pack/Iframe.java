package my_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Iframe {
	
	@Test
	public void iframe() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("file:///D:/ST/test.html");
		int size=driver.findElements(By.tagName("iframe")).size();
		System.out.println("Total frames in application:"+size);
		driver.switchTo().frame("w3c");
		driver.findElement(By.className("navbar-toggle")).click();
		driver.switchTo().defaultContent();

		
	}

}
