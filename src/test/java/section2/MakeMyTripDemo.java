package section2;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTripDemo {

	public static void main(String[] args) throws AWTException, InterruptedException   {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//---------DATA--------------
		String fromCity="Bengaluru";
		String toCity="Dubai";
		String expectedMonthAndYear="December 2026";
		String expectedDate="1";
		String adults="2";
		String children="1";
		
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.className("commonModal__close")).click();
		driver.findElement(By.xpath("//label[@for='fromCity']")).click();
		driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys(fromCity);
		driver.findElement(By.xpath("//li[@class='react-autosuggest__suggestion react-autosuggest__suggestion--first']")).click(); //inspect after passing value to the from TF
		driver.findElement(By.xpath("//label[@for='toCity']")).click();
		driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys(toCity);
		driver.findElement(By.xpath("//li[@class='react-autosuggest__suggestion react-autosuggest__suggestion--first']")).click();
		while(true)
		{
			String actualMonthAndYear=driver.findElement(By.xpath("//div[@class='DayPicker-Caption']")).getText(); //we will work on 1st calendar
			if(actualMonthAndYear.equals(expectedMonthAndYear))
				break;
			else
			{
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
				Thread.sleep(1000);
				
			}
		}
		driver.findElement(By.xpath("//p[text()='"+expectedDate+"']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//label[@for='travellers']")).click();
		
		driver.findElement(By.xpath("//li[@data-cy='adults-"+adults+"']")).click();
		driver.findElement(By.xpath("//li[@data-cy='children-"+children+"']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='APPLY']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Search']")).click();
		driver.quit();
		
		
	}
}
