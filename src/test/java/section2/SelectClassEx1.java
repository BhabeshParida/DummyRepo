package section2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassEx1 {

	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		Thread.sleep(2000);
		WebElement countCode = driver.findElement(By.cssSelector("#country_code"));
		countCode.click();
		Thread.sleep(2000);
		
		Select sel1=new Select(countCode);
		sel1.selectByValue("+91");
		
		WebElement count = driver.findElement(By.cssSelector("#select3"));
		count.click();
		Thread.sleep(2000);
		
		Select sel2=new Select(count);
		sel2.selectByIndex(7);
		

		WebElement state = driver.findElement(By.cssSelector("#select5"));
		state.click();
		Thread.sleep(2000);
		
		Select sel3=new Select(state);
		sel3.selectByVisibleText("Odisha");
		
		//to check is the dropdown is single select or multiselect
		boolean check=sel3.isMultiple();
		System.out.println(check);
		
		
		Thread.sleep(3000);
		driver.quit();
		

	}

}
