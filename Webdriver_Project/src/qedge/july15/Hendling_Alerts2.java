package qedge.july15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Hendling_Alerts2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		String alert_mess = driver.switchTo().alert().getText();
		System.out.println(alert_mess);
		Thread.sleep(5000);
		//click cancel button
		driver.switchTo().alert().dismiss();
		Thread.sleep(5000);
		//capture web page text
		String message = driver.findElement(By.xpath("//p[@id='result']")).getText();
		System.out.println(message);
		Thread.sleep(3000);
		driver.quit();
		
		
		

	}

}
