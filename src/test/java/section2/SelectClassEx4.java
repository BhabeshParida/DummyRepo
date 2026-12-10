package section2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassEx4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
		Thread.sleep(2000);
		WebElement ele=driver.findElement(By.id("select-multiple-native"));
		Select sel=new Select(ele);
		Thread.sleep(2000);
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		Thread.sleep(2000);
		sel.selectByVisibleText("Mens Casual Premium ..."); 	//deselect this option
		Thread.sleep(2000);
		sel.selectByVisibleText("Pierced Owl Rose Gol...");
		Thread.sleep(2000);
		sel.deselectByIndex(1);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		Thread.sleep(2000);
		List <WebElement> prices=driver.findElements(By.xpath("//tbody/tr/td[2]"));
		double sum=0;
		for(WebElement price: prices)
		{
			String prc=price.getText();
			Double value=Double.parseDouble(prc);
			sum+=value;
			
		}
		System.out.println("Sum is: "+sum);
		
		driver.quit();
		
		
		
		
		

	}

}
