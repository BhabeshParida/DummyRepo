package section2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoAppsTC2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Mouse Hover']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Tab']")).click();
		Thread.sleep(2000);
		WebElement men=driver.findElement(By.xpath("//li[@class='Men p-4 relative']"));
		Thread.sleep(2000);
		Actions act=new Actions(driver);
		act.moveToElement(men).perform();
		Thread.sleep(2000);
		WebElement menTW=driver.findElement(By.xpath("//li[@class='Men p-4 relative']/section/ul/li/span"));
		Thread.sleep(2000);
		act.moveToElement(menTW).perform();
		Thread.sleep(2000);
		WebElement menTS=driver.findElement(By.xpath("//span[text()=\"Men's Top wear\"]/following-sibling::section//span"));
		Thread.sleep(2000);
		act.moveToElement(menTS).perform();
		Thread.sleep(2000);
		List<WebElement>disc= driver.findElements(By.xpath("//li[@class='Men_2']//ul//li[contains(text(),'more')]"));
		for(WebElement discounts:disc)
		{
//			if(discounts.getText().contains("40% or more")) 
//			{
//				break;
//			}
//			else
//			{
//				System.out.println(discounts.getText());
//			}
			String dis=discounts.getText();
			String value= dis.split("%")[0];
			int num=Integer.parseInt(value);
			if(num>=50)
			{
				System.out.println(dis);
			}
			
		}
		
		Thread.sleep(3000);
		driver.quit();
		

	}

}
