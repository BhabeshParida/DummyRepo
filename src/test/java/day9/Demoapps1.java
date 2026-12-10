package day9;

import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
 

public class Demoapps1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		Random r=new Random();
		int rand =r.nextInt(1000);
		String name="Robin"+rand;
		String email="robin"+rand+"@gmail.com";
		
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.name("name")).sendKeys(name);
		Thread.sleep(2000);
		driver.findElement(By.name("email")).sendKeys(email);
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("robin@123");
		Thread.sleep(2000);
		driver.findElement(By.tagName("button")).submit();
		Thread.sleep(2000);
		String actual_url=driver.getCurrentUrl();
		if(actual_url.contains("login"))
			System.out.println("Registration Successful");
		else
			System.out.println("Registration Failed");
		Thread.sleep(2000);
		
		driver.findElement(By.id("email")).sendKeys(email);
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Robin@123");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Register Now")).click();
		Thread.sleep(2000);
		
		String actual_status=driver.getCurrentUrl();
		if(actual_status.contains("ui"))
			System.out.println("Registration page is displayed");
		else
			System.out.println("Registration page is not dispalyed");
		
		
		driver.quit();
		
	}

}
