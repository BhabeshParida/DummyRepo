package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoapps3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement nameTF=driver.findElement(By.id("name"));
		Thread.sleep(2000);
		nameTF.sendKeys("Robin");
		Thread.sleep(2000);
		nameTF.clear();
		Thread.sleep(2000);
		nameTF.sendKeys("John");
		Thread.sleep(2000);
		WebElement emailTF=driver.findElement(By.id("email"));
		Thread.sleep(2000);
		System.out.println("Email Place Holder is :"+emailTF.getAttribute("placeholder"));
		driver.quit();
		
		
	}
}