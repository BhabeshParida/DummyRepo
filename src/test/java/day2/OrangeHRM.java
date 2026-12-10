package day2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRM {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		driver.findElement(By.name("username")).sendKeys("Admin");
		Thread.sleep(2000);
		WebElement PwdTF = driver.findElement(By.name("password"));
		PwdTF.sendKeys("admin123");
//		PwdTF.submit();
		Thread.sleep(2000);
		driver.findElement(By.tagName("button")).click();
		Thread.sleep(2000);
		String expected_title="dashboard";
		if("dashboard".contains(expected_title))
			System.out.println("DashBoard Page is Displayed");
		else
			System.out.println("DashBoard page is not dispalyed");
		driver.quit();
	}

}
