import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipcart_automation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		WebElement search_box=driver.findElement(By.name("q"));
		search_box.sendKeys("iphone 16 pro max");
		search_box.submit();
		
		List<WebElement> priceElements=driver.findElements(By.cssSelector("[class='Nx9bqj _4b5DiR']"));
		Map<WebElement, Integer>map=new HashMap<WebElement, Integer>();
		
		
		for(int i=0;i<=priceElements.size();i++) {
			if(priceElements.get(i).getText()!="") {
			map.put(priceElements.get(i),Integer.parseInt(priceElements.get(i).getText().replaceAll(",","")));
			}
			
			
		}
		List<Entry<WebElement,Integer>> le=new ArrayList<Map.Entry<WebElement,Integer>>(map.entrySet());
		le.sort(Entry.comparingByValue());
		
		for(Entry e:le) {
			System.out.println(e.getValue());
		}
		
		
//		
//		String mainpage=driver.getWindowHandle();
//		System.out.println("page id"+mainpage);
//		
//		driver.findElement(By.xpath("//div[normalize-space()='Apple iPhone 16 Pro Max (Desert Titanium, 256 GB)']")).click();
//		
//		
//	Set<String> allpages=driver.getWindowHandles();
//	
//	int size=allpages.size();
//		System.out.println("size is"+size);
//		for(String p:allpages) {
//			if(!p.equals(mainpage)) {
//				driver.switchTo().window(p);
//				break;
//			}
//			
//		}
	}

}
