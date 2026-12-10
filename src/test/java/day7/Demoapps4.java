package day7;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demoapps4 {

	public static void main(String[] args) throws  IOException, InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
		
		
		

		Thread.sleep(2000);

		driver.get("https://www.flipkart.com/");

		Thread.sleep(2000);
		
		driver.findElement(By.className("b3wTlE")).click();
		Thread.sleep(2000);

		WebElement search = driver.findElement(By.xpath("//input[contains(@class,'nw1UBF')]"));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@class,'nw1UBF')]")));
		//wait.until(ExpectedConditions.visibilityOf(search));

		Thread.sleep(2000);

		String tooltip = search.getAttribute("title");
		//wait.until(ExpectedConditions.visibilityOf(tooltip));


		System.out.println(tooltip);

		if (tooltip.equals("Search for Products, Brands and More"))
			System.out.println("Validation successful");
		else
			System.out.println("Validation Failed");

		Thread.sleep(2000);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
        File perm = new File("./src/test/resources/Screenshot/sc1.png");
        FileHandler.copy(temp, perm);
		System.out.println("Screenshot taken successfully");

		driver.quit();
	}
}