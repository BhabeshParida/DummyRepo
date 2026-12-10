package day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart4 {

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
			WebElement product_name=driver.findElement(By.xpath("//div[text()='Apple iPhone 17 Pro Max (Silver, 2 TB)']"));
			Thread.sleep(2000);
			WebElement product_price=driver.findElement(By.xpath("//div[text()='Apple iPhone 17 Pro Max (Silver, 2 TB)']/../../..//div[@class='hZ3P6w DeU9vF']"));
			//price is dynamic- that's why we take that product class as reference to locate that specific price
			
			String name= product_name.getText();
			String price=product_price.getText();
			
			System.out.println(name+" --> "+price);
			driver.quit();
			
	}

}
