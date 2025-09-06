package qedge.july15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Handling_Alerts3 {

	public static void main(String[] args) throws Throwable {
	WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		//enter some text in alert textbox
		driver.switchTo().alert().sendKeys("santos");
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		//capture web text
		String message = driver.findElement(By.xpath("//p[@id='result']")).getText();
		System.out.println(message);
		Thread.sleep(3000);
		driver.quit();
		
		

		
		
		
		

	}

}
