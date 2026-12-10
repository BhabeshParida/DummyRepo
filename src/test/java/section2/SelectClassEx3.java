package section2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassEx3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(2000);
		WebElement countryDropDown=driver.findElement(By.id("select3"));
		Thread.sleep(2000);
		countryDropDown.click();
		Thread.sleep(2000);
		Select sel1=new Select(countryDropDown);
		Thread.sleep(2000);
		sel1.selectByValue("India");
		Thread.sleep(2000);
		
		WebElement stateDropDown=driver.findElement(By.id("select5"));
		Thread.sleep(2000);
		Select sel2=new Select(stateDropDown);
		Thread.sleep(2000);
		List<WebElement> options=sel2.getOptions();
		for(WebElement opt:options)
		{
//			String text=opt.getText();
//			
//			if(text.charAt(0)=='T')
//			{
//				System.out.println(text);
//			}
			//--------------or-----------------
			if(opt.getText().startsWith("T"))
			{
				IO.println(opt.getText());
			}
		}
		
		Thread.sleep(2000);
		driver.quit();
	}

}
