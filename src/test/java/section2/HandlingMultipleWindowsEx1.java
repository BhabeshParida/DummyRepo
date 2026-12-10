package section2;


import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindowsEx1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/"); 
		driver.findElement(By.className("b3wTlE")).click();
		driver.findElement(By.name("q")).sendKeys("iphone 17 pro max",Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class='RG5Slk'])[1]")).click();
		
		String phandle=driver.getWindowHandle();
		System.out.println("Parent Window Handle is: "+phandle);
		Set<String>handles=driver.getWindowHandles();
		for(String id:handles)
		{
			if(!phandle.equals(id))
			{
				driver.switchTo().window(id);
				System.out.println("Child Window Handle is : "+id);
//				driver.findElement(By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _1psv1ze29 _1psv1ze90 _7dzyg24v'])[1]")).click();
				driver.close();
			}
		}
		
	}

}
