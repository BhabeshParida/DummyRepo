package section2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cockroaches {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		driver.findElement(By.className("gLFyf")).sendKeys("Cockroach");
		Thread.sleep(2000);
		List<WebElement> allOptions=driver.findElements(By.xpath("//div[@class='wM6W7d']/span[contains(text(),'cockroach')]"));
		Thread.sleep(2000);
		for(WebElement opt:allOptions)
		{
			System.out.println(opt.getText());
			Thread.sleep(500);
		}
		Thread.sleep(2000);
		allOptions.get(allOptions.size()-1).click();
		Thread.sleep(50000);
		driver.quit();
		
		
	}

}
