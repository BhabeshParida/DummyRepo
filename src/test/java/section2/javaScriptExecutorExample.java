package section2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class javaScriptExecutorExample {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		WebElement login = driver.findElement(By.xpath("//span[text()='Login']"));
		Actions act=new Actions(driver);
		act.moveToElement(login).perform();
		WebElement furniture=driver.findElement(By.xpath("//div[text()='Furniture']"));
//		furniture.click();
		JavascriptExecutor jse=(JavascriptExecutor) driver;
//		jse.executeScript("document.querySelector(\"#container > div > div.HaReuk > div > div > div > div > div > div > div > div > div > div.FO_kXv > div > div > div:nth-child(3) > div > div > div > div > div > div > div > div:nth-child(12) > div > div > div > a > div > div > div.css-146c3p1.r-dnmrzs.r-1udh08x.r-1udbk01.r-3s2u2q.r-1iln25a.r-1b1g84l.r-tuq35u.r-u8s1d.r-q4m81j.r-1r0gou5\").click();");
		jse.executeScript("arguments[0].click();",furniture,"eweyg","euyge"); //variable arguments
		Thread.sleep(2000);
		WebElement searchbar=driver.findElement(By.name("q"));
//		jse.executeScript("document.querySelector(\"#container > div > div.HaReuk > div > div > div > div > div > div > div > div > div > div.FO_kXv > div > div > div:nth-child(2) > div > div > div > div > div > header > div.lfFUxn > div.olwU0Z.CXZSEo > form > div > div > input\").value='iphone 17';");
		jse.executeScript("arguments[0].value=arguments[1]", searchbar,"iphone 17");
		Thread.sleep(2000);
		jse.executeScript("arguments[0].style.border='3px red solid';", searchbar);
		
		
//		driver.quit();
		

	}

}
