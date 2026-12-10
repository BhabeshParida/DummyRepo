package day2;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class FacebookApps {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login.php/");
		Thread.sleep(2000);
		List<WebElement> totalHyperLinks=driver.findElements(By.tagName("a"));
		System.out.println("Total Numbers of HyperLinks: "+ totalHyperLinks.size());
		for(WebElement link : totalHyperLinks)
		{
			System.out.println(link.getText());
		}
		
		driver.quit();
		
	}

}
