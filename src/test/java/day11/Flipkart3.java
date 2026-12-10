package day11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart3 {
	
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
		List <WebElement> products=driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		Thread.sleep(2000);
		List <WebElement> prices=driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']")); 
		Thread.sleep(2000);
//		System.out.println(products.size());
//		System.out.println(prices.size());
		for(int i=0;i<products.size();i++)
		{
			if(products.get(i).getText().contains("Apple iPhone 17 Pro Max"))
			{
				String pric=prices.get(i).getText();
				System.out.println(products.get(i).getText() + " -> " + pric);
				break;
			}
			
		}
		driver.quit();
	}

}
