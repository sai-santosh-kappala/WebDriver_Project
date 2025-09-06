package qedge.july24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_ConditionalMethod {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("http://orangehrm.qedgetech.com/");
		Thread.sleep(3000);
		//verify username textbox is enabled or disabled
		WebElement element = driver.findElement(By.xpath("(//input[contains(@name,'txt')])[1]"));
		boolean is_enabled =element.isEnabled();
		System.out.println(is_enabled);
		if (is_enabled)
		{
			//if username is true enter username
			element.sendKeys("Admin");
			
		}  
		//store password into webelement 
		WebElement password = driver.findElement(By.xpath("(//input[contains(@name,'txt')])[2]"));
		boolean value_pass = password.isEnabled();
		System.out.println(value_pass);
		if (value_pass)
		{
			//if usrename is true enter password
			password.sendKeys("Qedge123!@#");
			
		}
		driver.findElement(By.xpath("//input[contains(@name,'Submit')]")).click();
		Thread.sleep(5000);
		driver.quit();
		
	}

}


