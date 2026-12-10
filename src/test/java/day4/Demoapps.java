package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoapps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.name("name")).sendKeys("robin");
		Thread.sleep(2000);
		driver.findElement(By.name("email")).sendKeys("robin@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("robin@123");
		Thread.sleep(2000);
		driver.findElement(By.tagName("button")).click();
		
		String expected_result="login";
		String actual_result = driver.getCurrentUrl();
		if(actual_result.contains(expected_result))
			System.out.println("Login page is Displayed");
		else
			System.out.println("Login page is not displayed");
		
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Register Now")).click(); //nbsp is there so we have to go for partiallinktext
		String expected_result2="ui";
		String actual_result2 = driver.getCurrentUrl();
		if(actual_result2.contains(expected_result2))
			System.out.println("Registration page is Displayed");
		else
			System.out.println("Registration page is not displayed");
		
		driver.quit();
		
		
	}
	

}
