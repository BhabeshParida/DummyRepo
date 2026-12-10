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

public class MouseActionsEx2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Right Click']")).click();
		Thread.sleep(2000);
		WebElement t1=driver.findElement(By.xpath("//button[text()='Right Click']"));
		Thread.sleep(2000);
		
		Actions act=new Actions(driver);
		act.contextClick(t1).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Yes']")).click();
		WebElement msg=driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']"));
		if(msg.isDisplayed())
		{
			System.out.println("Message is Displayed");
		}
		else
		{
			System.out.println("Message is not displayed");
		}
		
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//a[text()='Double Click']")).click();
		Thread.sleep(2000);
		WebElement msg2=driver.findElement(By.xpath("//button[text()='No']"));
		Thread.sleep(2000);
		act.doubleClick(msg2).perform();
		Thread.sleep(2000);
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\parid\\eclipse-workspace\\Seleniumwebdriver\\src\\test\\resources\\Screenshot\\screen2.png");
		Files.copy(src, dest);
		
		Thread.sleep(2000);
		driver.quit();

	}

}
