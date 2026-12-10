package section2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingIframeEx1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		driver.findElement(By.xpath("//section[text()='iframes']")).click();
//		driver.findElement(By.cssSelector("#username")).sendKeys("Robin");   //NoSuchElementException- because this is inside iframe tag
		
//		WebElement ele=driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
//		driver.switchTo().frame(ele);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.name("username")).sendKeys("Robin",Keys.TAB,"Robin@123",Keys.ENTER);
		driver.switchTo().defaultContent();
		
		driver.findElement(By.linkText("Multiple iframe")).click();
		
		Thread.sleep(1000);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Admin@gmail.com",Keys.TAB,"Admin@1234",Keys.TAB,"Admin@1234",Keys.ENTER);
		driver.switchTo().defaultContent();
		
		Thread.sleep(1000);
		driver.switchTo().frame(1);
		driver.findElement(By.name("username")).sendKeys("SuperAdmin@gmail.com",Keys.TAB,"SuperAdmin@1234",Keys.ENTER);
		driver.switchTo().defaultContent();
		
		driver.findElement(By.linkText("Nested with Multiple iframe")).click();
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		driver.findElement(By.cssSelector("#email")).sendKeys("Admin@gmail.com");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		driver.findElement(By.cssSelector("#password")).sendKeys("Admin@1234");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(2);
		driver.findElement(By.cssSelector("#confirm")).sendKeys("Admin@1234");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(3);
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		
		Thread.sleep(2000);
		driver.quit();
		
	}

}
