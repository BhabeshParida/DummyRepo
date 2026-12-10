package day6;

import org.openqa.selenium.By;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartApps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("iphone 17 pro max");
		driver.findElement(By.xpath("//button[@class='XFwMiH']")).submit();
		WebElement validate = driver.findElement(By.xpath("//span[contains(text(),'Showing')]"));
		if(validate.isDisplayed())
			System.out.println("Product List Page is Displayed");
		else
			System.out.println("Product List Page is not Displayed");
//		WebElement firstSearch = driver.findElement(By.xpath("//div[@class='RG5Slk']"));
		List <WebElement> allprod = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		Thread.sleep(2000);
		WebElement firstProd =allprod.get(0);
		Thread.sleep(2000);
//		firstSearch.click();
		firstProd.click();
		Thread.sleep(2000);
//		System.out.println(firstSearch.getText());
		System.out.println(firstProd.getText());
	
		driver.quit();
		
	}

}
