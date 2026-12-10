package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRM {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.tagName("button")).click();
		Thread.sleep(2000);
		String expected_result="dashboard";
		String actual_result=driver.getCurrentUrl();
		if(actual_result.contains(expected_result))
//		if(expected_result.contains(actual_result)) //"dashboard".contains(full_url) -not possible
		{
			System.out.println("Dashboard is Displayed");
		}
		else
		{
			System.out.println("Dashboard is not displayed");
		}
		driver.quit();
	}

}
