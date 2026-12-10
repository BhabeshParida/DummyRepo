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

public class DemoAppsTC1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
		Thread.sleep(2000);
		WebElement mobE1=driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		Thread.sleep(2000);
		WebElement mobE2 =driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		
		Thread.sleep(2000);
		WebElement mobAcc=driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		Thread.sleep(2000);
		Actions act=new Actions(driver);
		act.dragAndDrop(mobE1, mobAcc).perform();
		Thread.sleep(2000);
		act.dragAndDrop(mobE2, mobAcc).perform();
		Thread.sleep(2000);
		
		WebElement lapE1=driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		Thread.sleep(2000);
		WebElement lapE2 =driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		Thread.sleep(2000);
		
		WebElement lapAcc=driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		act.dragAndDrop(lapE1, lapAcc).perform();
		Thread.sleep(2000);
		act.dragAndDrop(lapE2, lapAcc).perform();
		Thread.sleep(2000);
		
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\parid\\eclipse-workspace\\Seleniumwebdriver\\src\\test\\resources\\Screenshot\\screen3.png");
		Files.copy(src, dest);
		
		driver.quit();

	}

}
