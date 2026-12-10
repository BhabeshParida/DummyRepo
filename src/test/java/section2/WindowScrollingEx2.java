package section2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowScrollingEx2 {
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_3lda0bxyzj_e&adgrpid=155259813513&hvpone=&hvptwo=&hvadid=808942239990&hvpos=&hvnetw=g&hvrand=588085681514949269&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062013&hvtargid=kwd-365295376496&hydadcr=5620_2499410&gad_source=1");
		Thread.sleep(2000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Shoes",Keys.ENTER);
		Thread.sleep(2000);
		
		//using Robot class
//		Robot r =new Robot();
//		r.keyPress(KeyEvent.VK_PAGE_DOWN);
//		r.keyRelease(KeyEvent.VK_PAGE_DOWN);
		
		//using enum
//		Actions act=new Actions(driver);
//		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		//using mouse Actions
		
//		Actions act=new Actions(driver);
//		WebElement ele=driver.findElement(By.xpath("//span[text()='Coupons']"));
//		act.scrollToElement(ele).perform();
		
//		Actions act=new Actions(driver);
//		WebElement ele=driver.findElement(By.xpath("//span[text()='Coupons']"));
//		int y=ele.getLocation().getY();
//		act.scrollByAmount(0, y).perform();
		
		//using JavascriptExecutor
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		WebElement ele=driver.findElement(By.xpath("//span[text()='Coupons']"));
		int y=ele.getLocation().getY();
		jse.executeScript("window.scrollBy(0,"+y+");");
		
		
		
		
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
