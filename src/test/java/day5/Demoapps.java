package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoapps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='Without placeholder']")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("name")).sendKeys("robin");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("robin@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("robin@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Register']")).submit();
		Thread.sleep(2000);
		WebElement msg=driver.findElement(By.xpath("//div[@class='go3958317564']"));
		if(msg.isDisplayed())
		{
			System.out.println("Registration successful");
		}
		else
		{
			System.out.println( "Registration failed");

		}
		driver.quit();
	}

}
