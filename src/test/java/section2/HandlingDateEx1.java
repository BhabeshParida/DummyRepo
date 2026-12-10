package section2;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class HandlingDateEx1 {

	public static void main(String[] args) throws IOException {
		Calendar cal=Calendar.getInstance();  //create Calendar object
		System.out.println(cal);
		cal.add(Calendar.DAY_OF_MONTH, 10);
		
//		cal.add(Calendar.MONTH, 2);
//		cal.add(Calendar.YEAR, 1);
		
		Date d=cal.getTime();
		System.out.println(d);
//		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/YYYY hh:mm:ss");
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");  //Create Date Formatter
		String dateStamp=sdf.format(d);
		System.out.println(dateStamp);
		
	
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		driver.findElement(By.xpath("//section[text()='Date Picker']")).click();
		driver.findElement(By.xpath("//input[@placeholder='Select A Date']")).sendKeys(dateStamp);
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".\\src\\test\\resources\\Screenshot\\Screen6.png");
		Files.copy(src, dest);
		
		driver.quit();
		

	}

}
