package section2;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowScrollingEx1 {
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.className("b3wTlE")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("iphone 17 pro max",Keys.ENTER);
		Thread.sleep(2000);
		//using keyboard action (Robot class)
		
//		Robot r=new Robot();
//		for(int i=1;i<5;i++) {   //4 times it will scroll down
//			r.keyPress(KeyEvent.VK_PAGE_DOWN);
//			r.keyRelease(KeyEvent.VK_PAGE_DOWN);
//			Thread.sleep(500);
//		}
		//using keys Enum
		
//		Actions act=new Actions(driver);
//		act.sendKeys(Keys.PAGE_DOWN).perform(); //presses PAGE_DOWN and releases PAGE_DOWN
//		act.keyDown(Keys.PAGE_DOWN).perform(); //presses PAGE_DOWN 	and keeps holding it
		
		//using mouse actions( scrollToElement() )
		
//		WebElement ele=driver.findElement(By.xpath("//div[text()='Speciality']"));
//		Actions act=new Actions(driver);
//		act.scrollToElement(ele).perform();   //the webElement will show in bottom
		
		//scrollByAmount()
	
//		WebElement ele=driver.findElement(By.xpath("//div[text()='Speciality']"));
//		int y = ele.getLocation().getY();
//		Actions act=new Actions(driver);
//		act.scrollByAmount(0, y).perform(); //the webElement will show in top
		
		//using JavascriptExecutor
		
		WebElement ele=driver.findElement(By.xpath("//div[text()='Speciality']"));
		int y = ele.getLocation().getY();
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,"+y+");");  //js code    //the webElement will show in top
		
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
