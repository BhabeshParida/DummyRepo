package day6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("Samsung Mobiles");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='XFwMiH']")).submit();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
		Thread.sleep(2000);
		List <WebElement> allprod= driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		int i=1;
		for(WebElement allprods:allprod)
		{
			System.out.println(i+" : "+allprods.getText());
			i++;
		}
		Thread.sleep(2000);
		
		driver.close();
	}

}
