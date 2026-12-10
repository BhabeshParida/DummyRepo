package day6;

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
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Yes']")).click();
		Thread.sleep(2000);
		WebElement status=driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']"));
		Thread.sleep(2000);
		if(status.getText().equals("You selected \"Yes\""))
		{
			System.out.println("Successful");
		}
		else
		{
			System.err.println("Failed");
		}
		Thread.sleep(2000);
		driver.quit();
		
	}

}
