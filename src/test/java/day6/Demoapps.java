package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoapps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='domain_b']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='mode_b']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='mode_e']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='mode_g']")).submit();
		Thread.sleep(2000);
		WebElement status= driver.findElement(By.xpath("//div[@class='go3958317564']"));
		//System.out.println(status.getText());
		if(status.isDisplayed())
			System.out.println("Successfully Submitted");
		else
			System.out.println("Failed");

		driver.quit();
	}

}
