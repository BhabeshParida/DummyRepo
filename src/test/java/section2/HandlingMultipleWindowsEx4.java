package section2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMultipleWindowsEx4 {

	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Scroll']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//section[text()='Scroll'])[2]")).click();
		driver.findElement(By.xpath("//a[text()='Horizontal']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=\"Open In New Tab\"]")).click();
		String pHandle=driver.getWindowHandle();
		System.out.println(driver.getCurrentUrl());
		Set<String> allHandles=driver.getWindowHandles();
		for(String id:allHandles)
		{
			if(!pHandle.equals(id))
			{
				driver.switchTo().window(id);
				System.out.println(driver.getCurrentUrl());
			}
		}
		Thread.sleep(2000);
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(5000,0);");
//		driver.quit();
		
//		Actions act =new Actions(driver); //using mouse actions
//		act.scrollByAmount(8000, 0).perform();
//		Thread.sleep(3000);
//		driver.quit();
//		
//		Robot r=new Robot();  //using robot class
//		for(int i=0; i<150; i++) {
//			r.keyPress(KeyEvent.VK_RIGHT);
//			r.keyRelease(KeyEvent.VK_RIGHT);
//			Thread.sleep(100);
//		}
		

	}

}
