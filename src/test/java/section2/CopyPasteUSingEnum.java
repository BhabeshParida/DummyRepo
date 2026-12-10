package section2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyPasteUSingEnum {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement nameTF=driver.findElement(By.id("name"));
		Thread.sleep(2000);
		nameTF.click();
		Thread.sleep(2000);
		nameTF.sendKeys("Robin",Keys.CONTROL,"a");
		Thread.sleep(2000);
		nameTF.sendKeys(Keys.CONTROL,"c");
		Thread.sleep(2000);
		nameTF.sendKeys( Keys.TAB,Keys.CONTROL,"v");
		Thread.sleep(2000);
		driver.quit();
	}
	
}
