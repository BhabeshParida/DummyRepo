package section2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class FlipkartScreenShot {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("b3wTlE")).click(); //handle pop up
		Thread.sleep(2000);
		WebElement serachTF=driver.findElement(By.name("q"));
		Thread.sleep(2000);
		serachTF.sendKeys("iphone 17 pro max");
		Thread.sleep(2000);
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\parid\\eclipse-workspace\\Seleniumwebdriver\\src\\test\\resources\\Screenshot\\fk.png");
		Files.copy(src, dest);
		 
		
		driver.quit();
		
		
	}

}
