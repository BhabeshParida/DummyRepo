package day11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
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
		List<WebElement> items=driver.findElements(By.xpath("//div[@class='jIjQ8S']"));
		
		for(WebElement item:items)
		{
			String name=item.findElement(By.xpath(".//div[@class='RG5Slk']")).getText();
			//NOTE: Use dot (.) before // bcoz it will search inside current item only. // which searches from the entire page again, not inside the current item.
			String price=item.findElement(By.xpath(".//div[@class='hZ3P6w DeU9vF']")).getText();
			
			System.out.println(name+" --> "+price);
		}
		driver.quit();
	}

}
