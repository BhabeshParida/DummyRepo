package day7;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoapps1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Selected']")).click();
		Thread.sleep(2000);
		WebElement emailCheckBox=driver.findElement(By.xpath("//input[@value='email']"));
		WebElement sandalsCheckBox=driver.findElement(By.xpath("//input[@value='sandal']"));
		WebElement sameProCheckBox=driver.findElement(By.xpath("//input[@value='samePro']"));
		if(emailCheckBox.isSelected() && sandalsCheckBox.isSelected() && sameProCheckBox.isSelected())
		{
			System.out.println("Validation Successful");
		}
		else
		{
			System.out.println("Validation is failed");
		}
		
		List<WebElement> opt=driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement check: opt)
		{
			if(!check.isSelected()) //those are not selected, click on it
			{
				check.click();
				Thread.sleep(1000);
			}
		}
		driver.quit();
	}

}
