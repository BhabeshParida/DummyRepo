package section2;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class UploadMultipleFileWithSVG {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		driver.findElement(By.linkText("Multiple select")).click();
		WebElement UploadFileEle=driver.findElement(By.xpath("//input[@name='file']"));
		Thread.sleep(2000);
		UploadFileEle.sendKeys("D:\\EPAUTI.pdf"+"\n"+"D:\\Bhabesh Parida SDET.pdf");  //The <input> element must have the attribute multiple.
		// You can print the uploaded filenames:
		List<WebElement> files =driver.findElements(By.xpath("//li"));
		for (int i = 0; i < 2; i++) {
		    System.out.println(files.get(i).getText());
		}
		driver.findElement(By.xpath("(//*[local-name()='svg' and @class='text-red-600 text-lg cursor-pointer ms-4'])[2]")).click();  //svg tag handling
//		driver.findElement(By.cssSelector("(//*[name()='svg'])[2]")).click();
//		driver.findElement(By.cssSelector("svg[class='text-red-600 text-lg cursor-pointer ms-4']")).click();  //locate 1st file
		
		//locate 2nd file
//		List<WebElement> svgList = driver.findElements(By.cssSelector("svg[class='text-red-600 text-lg cursor-pointer ms-4']"));
//			svgList.get(1).click();   // Clicks the 2nd SVG
			
		Calendar cal=Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh-mm-ss");
		String dateTimeStamp= sdf.format(d);
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".\\src\\test\\resources\\Screenshot\\File-"+dateTimeStamp+".jpg");
		Files.copy(src, dest);
		
		
		
		
		
		
		

	}

}
