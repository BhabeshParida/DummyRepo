package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoapps2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Radio Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Disabled']")).click();
		Thread.sleep(2000);
		WebElement upibtn= driver.findElement(By.cssSelector("#attended_ab"));
		if(upibtn.isEnabled())
		{
			System.out.println("Upi radio button is enabled");
		}
		else
		{
			System.out.println("Upi radio button is disabled");
		}
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
