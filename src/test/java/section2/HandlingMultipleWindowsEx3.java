package section2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindowsEx3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
//		String pId=driver.getWindowHandle();
//		Set<String> allIds=driver.getWindowHandles();
//		for(String id:allIds)
//		{
//			if(!id.equals(pId))
//			{
//				driver.switchTo().window(id);
//			}
//		}
		
		String expectedUrl="/product/1";
		Set<String> allIds=driver.getWindowHandles();
		for(String id:allIds) //for getting specific tab value 
		{
			
			driver.switchTo().window(id);
			String actualUrl=driver.getCurrentUrl();
			if(actualUrl.contains(expectedUrl))
			{
				WebElement price=driver.findElement(By.xpath("//h1/following-sibling::p[@class='text-gray-800 font-semibold text-lg mb-3']"));
				System.out.println("Price of the Luxury Watch: "+price.getText());
//				break;
			}
			
		}
		
		for(String ids:allIds) //for fetching title of each tabs
		{
			driver.switchTo().window(ids);
			System.out.println("Title of this page is : "+driver.getTitle());
		}
		
//		driver.quit();
		
		for(String idd:allIds) //for closing each tabs
		{
			driver.switchTo().window(idd);
			driver.close();
			Thread.sleep(1000);
		}
	}

}
