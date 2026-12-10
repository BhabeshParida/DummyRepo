package section2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindowsEx5 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.className("b3wTlE")).click();
		driver.findElement(By.name("q")).sendKeys("iphone 17",Keys.ENTER);
		driver.findElement(By.className("RG5Slk")).click();
		String handle=driver.getWindowHandle();
		Set <String> handles= driver.getWindowHandles();
		for(String id:handles)
		{
			if(!id.equals(handle))
			{
				driver.switchTo().window(id);
			}
		}
		driver.findElement(By.xpath("//div[@style='transform: translateY(0px) scale(1);']")).click();
		WebElement msg=driver.findElement(By.xpath("//div[text()='Item added to cart']"));
		if(msg.isDisplayed())
			System.out.println("Item is added to cart");
		else
			System.out.println("Item is not added to cart");
		driver.findElement(By.xpath("//div[text()='GO TO CART']")).click();
		WebElement product=driver.findElement(By.xpath("//div[text()='Apple iPhone 17 (Black, 256 GB) ']"));
		if(product.isDisplayed())
			System.out.println("Product added to cart");
		else
			System.out.println("Product is not added to cart");
		String total=driver.findElement(By.xpath("//div[text()='Total Amount ']/following-sibling::div/div/div")).getText();
		System.out.println(total);
		driver.quit();
		

	}

}
