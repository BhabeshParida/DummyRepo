package day13;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoapps {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		WebElement Register_btn= driver.findElement(By.xpath("//button[@type='submit']"));
		Thread.sleep(2000);
		String color= Register_btn.getCssValue("background-color");
		System.out.println("BG color of Register Button is : "+color);
		
		WebElement nameTF= driver.findElement(By.id("name"));
		Thread.sleep(2000);
		WebElement emailTF= driver.findElement(By.id("email"));
		Thread.sleep(2000);
		
		//Horizontal Alignment(X)
		int nameTF_X= nameTF.getLocation().getX();
		Thread.sleep(2000);
		//Horizontal Alignment(X)
		int emailTF_X= emailTF.getLocation().getX();
		
		if(nameTF_X == emailTF_X)
			System.out.println("NameTF and EmailTF are in same Allignment(Horizontal Alignment)");
		else
			System.out.println("Allignment mismatch");
		
		Thread.sleep(2000);
		WebElement pwdTF= driver.findElement(By.name("password"));
		//height of password TF
		Thread.sleep(2000);
		System.out.println("Height of PasswordTF is : "+pwdTF.getSize().getHeight());
		
		
		driver.quit();
	}

}
