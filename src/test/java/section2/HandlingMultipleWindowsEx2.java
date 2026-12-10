package section2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class HandlingMultipleWindowsEx2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		driver.findElement(By.xpath("//a[text()='New Tab']")).click();
		Thread.sleep(2000);  
		driver.findElement(By.xpath("(//button[text()='view more'])[2]")).click();
		String handle=driver.getWindowHandle();
		Set<String> allHandles=driver.getWindowHandles();
		for(String id:allHandles)
		{
			if(!handle.equals(id))
			{
				driver.switchTo().window(id);
			}
		}
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\parid\\eclipse-workspace\\Seleniumwebdriver\\src\\test\\resources\\Screenshot\\product.png");
		Files.copy(src, dest);
		WebElement price=driver.findElement(By.xpath("//div[@class='max-w-md p-6 bg-white shadow-lg rounded-lg md:mr-8']//descendant::p[@class='text-gray-800 font-semibold text-lg mb-3']"));
		System.out.println(price.getText());
//		driver.close();
//		driver.switchTo().window(handle);
//		driver.close();
//		
		for(String ids:allHandles)
		{
			driver.switchTo().window(ids);
			driver.close();
			Thread.sleep(1000);
		}
		
		
		

	}

}
