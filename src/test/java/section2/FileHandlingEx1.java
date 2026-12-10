package section2;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class FileHandlingEx1 {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		driver.findElement(By.id("resume")).sendKeys("D:\\Assets\\Indiamap.pdf");
		
//		Using Random class but is can be repeated
		
//		Random r=new Random();
//		int rand=r.nextInt(100);
//		String File=".\\src\\test\\resources\\Screenshot\\File"+rand+".png";
		
		
//		using Calendar class
		Calendar cal= Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf= new SimpleDateFormat("dd-MM-YYYY hh-mm-ss");  //hh:mm:ss  should not be in this format bcoz  the file does not support :
		String dateTimeStamp=sdf.format(d);
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".\\src\\test\\resources\\Screenshot\\File-"+dateTimeStamp+".png");
		Files.copy(src, dest);
		
		driver.quit();
	}

}
