package day11;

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
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iphone 17 pro max");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='XFwMiH']")).submit();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
		Thread.sleep(2000);
		//product name
		List<WebElement> products=driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		Thread.sleep(2000);
		//price 
		List<WebElement> prices=driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		int j=1;
		for(int i=0;i<products.size();i++)
		{
			String prod=products.get(i).getText();
			String pric=prices.get(i).getText();
			
			System.out.println(j+" : "+prod+" -> "+pric);
			j++;
			Thread.sleep(500);
			
		}
		driver.quit();
	
	}

}
