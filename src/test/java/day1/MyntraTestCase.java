package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyntraTestCase {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl="shoes";  //shoes and Shoes are treated differently bcoz Java Strings are case-sensitive.
		WebDriver driver =new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("desktop-searchBar")).sendKeys("Shoes"); 
		Thread.sleep(2000); // wait for 2 seconds
		driver.findElement(By.className("desktop-searchBar")).sendKeys(Keys.ENTER); //It is a predefined constant,Represents a keyboard key
		Thread.sleep(2000);
//		driver.findElement(By.className("desktop-submit")).click();
		String actualUrl=driver.getCurrentUrl();
		String title = driver.getTitle();
	    System.out.println("Page Title: " + title);
		if(actualUrl.contains(expectedUrl))
		{
			System.out.println("Product list page is displayed");
		}
		else
		{
			System.out.println("Product list page is not displayed");
		}
		driver.quit();	
		
		
	}

}
