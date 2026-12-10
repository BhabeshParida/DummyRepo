package section2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileHandliingWithoutInputTagEx1 {

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		driver.findElement(By.linkText("Custom Button")).click();
		WebElement uploadFileEle=driver.findElement(By.xpath("//div[text()='Upload File']"));
		
		
//		String path = A normal piece of text.
//		StringSelection ss = That text wrapped in a clipboard-friendly container.
//		setContents() can only accept the clipboard-friendly container (StringSelection).
				
				
		StringSelection path=new StringSelection("D:\\EPAUTI.pdf");  //path object containing the file path.
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, null); //Copies that file path to the system clipboard so that Robot can paste it using Ctrl + V.
		Thread.sleep(2000);
		uploadFileEle.click();
		Thread.sleep(2000);
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
//		driver.quit();
		
	}
}
