package section2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class DemoAppsTC3 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Time Picker']")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Time Picker Clock")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='hh:mm aa']")).click();
		Thread.sleep(2000);
		
		WebElement clockHand=driver.findElement(By.xpath("//div[@class='MuiClockPointer-thumb css-118whkv']")); //hand
		Thread.sleep(2000);
		
		Actions a=new Actions(driver);
		
		WebElement hour=driver.findElement(By.xpath("//span[text()='5']")); //hour
		a.dragAndDrop(clockHand, hour).perform();
		
		Thread.sleep(2000);
		WebElement min=driver.findElement(By.xpath("//span[text()='45']")); //minute
		Thread.sleep(2000);

		a.dragAndDrop(clockHand, min).perform();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[text()='PM']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest1=new File("C:\\Users\\parid\\eclipse-workspace\\Seleniumwebdriver\\src\\test\\resources\\Screenshot\\screen4.jpg");
		Files.copy(src, dest1);
		
		Thread.sleep(2000);
		driver.close();
		
		

	}

}
