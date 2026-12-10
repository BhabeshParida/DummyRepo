 package day12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("b3wTlE")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iphone 17 pro max");
		Thread.sleep(2000);
		driver.findElement(By.className("XFwMiH")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
		Thread.sleep(2000);
		List<WebElement> allCB=driver.findElements(By.xpath("//span[text()='Add to Compare']"));
//		allCB.get(0).click();
//		Thread.sleep(2000);
//		allCB.get(2).click();
//		Thread.sleep(2000);
//		allCB.get(4).click();
//		Thread.sleep(2000);
//		allCB.get(23).click();
//		Thread.sleep(2000);
		
		//------------------OR--------------------
		
		for(int i=0;i<allCB.size();i++)
		{
			if(i==0 || i==2 || i==4 || i==allCB.size()-1)
			{
				allCB.get(i).click();
				Thread.sleep(2000);
			}
		}
		
		
		
//		allCB.get(5).click(); //ElementClickInterceptedException --it is a Selenium exception that occurs when Selenium tries to click an element, but another element blocks or covers it.
//		Thread.sleep(5000);
		
		allCB.get(allCB.size()-2).click();
		Thread.sleep(2000);
		WebElement msg=driver.findElement(By.xpath("//div[text()='You have already selected 4 products']"));
		if(msg.isDisplayed())
		{
			System.out.println("Warning message is displayed");
		}
		else
		{
			System.out.println("Warning message is not displayed");
		}
		System.out.println(msg.getText());
		
		driver.quit();
		
	}

}
