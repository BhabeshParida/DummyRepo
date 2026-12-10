package section2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FlipkartDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("b3wTlE")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iphone 15");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".XFwMiH")).click();
		Thread.sleep(2000);
		WebElement leftSlider=driver.findElement(By.cssSelector(".G12X4V"));
		Actions act=new Actions(driver);
		
		// Move right
		act.clickAndHold(leftSlider).moveByOffset(50, 0).release().perform();
//		Positive x-axis → Right
//		Negative x-axis → Left
//		y-axis usually 0 for horizontal sliders.
		Thread.sleep(2000);
		
		// Move left
		WebElement rightSlider=driver.findElement(By.xpath("//div[@class='lPYKVv jVLYlZ']/child::div"));
		act.clickAndHold(rightSlider).moveByOffset(-40, 0).release().perform();
		Thread.sleep(5000);
		
		driver.quit();
		

	}

}
