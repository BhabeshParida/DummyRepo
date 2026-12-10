package section2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyPasteRobot {
	public static void main(String[] args) throws InterruptedException, AWTException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement nameTF=driver.findElement(By.id("name"));
		Thread.sleep(2000);
		nameTF.click();
		Thread.sleep(2000);

		
		Robot r=new Robot();
		
		// Capital R
				r.keyPress(KeyEvent.VK_SHIFT);
				r.keyPress(KeyEvent.VK_R);
				r.keyRelease(KeyEvent.VK_R);
				r.keyRelease(KeyEvent.VK_SHIFT);
				
				// obin
				r.keyPress(KeyEvent.VK_O);
				r.keyRelease(KeyEvent.VK_O);
				r.keyPress(KeyEvent.VK_B);
				r.keyRelease(KeyEvent.VK_B);
				r.keyPress(KeyEvent.VK_I);
				r.keyRelease(KeyEvent.VK_I);
				r.keyPress(KeyEvent.VK_N);
				r.keyRelease(KeyEvent.VK_N);
							
				
				r.keyPress(KeyEvent.VK_CONTROL);
				r.keyPress(KeyEvent.VK_A);
				r.keyRelease(KeyEvent.VK_A);
				r.keyPress(KeyEvent.VK_C);
				r.keyRelease(KeyEvent.VK_C);
				
				Thread.sleep(2000);
				
				nameTF.sendKeys(Keys.TAB);
				Thread.sleep(2000);

				r.keyPress(KeyEvent.VK_V);
				r.keyRelease(KeyEvent.VK_V);
				r.keyRelease(KeyEvent.VK_CONTROL);
				
				
				Thread.sleep(1000);
				driver.quit();
				
	}

}
