package my_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon_website_automation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		//driver.manage().timeouts(Dur)
		driver.manage().deleteAllCookies();
		
		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		//searching item
		WebElement search_box=driver.findElement(By.id("twotabsearchtextbox"));
		search_box.sendKeys("boat ear buds");
		
		//Click on search button
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		driver.findElement(By.xpath("//h2[span='by Anker P20i True Wireless Earbuds, 10mm Drivers with Big Bass, Bluetooth 5.3, 30H Long Playtime, Water-Resistant, 2 Mics for AI Clear Calls, 22 Preset EQs, Customization via App']")).click();
		

	}

}
