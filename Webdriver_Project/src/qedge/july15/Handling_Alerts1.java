package qedge.july15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Alerts1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(3000);
		//click on button in webpage
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Thread.sleep(3000);
		//capture alert message
		String alert_mess = driver.switchTo().alert().getText();
		System.out.println(alert_mess);
		Thread.sleep(3000);
		//click ok button in alert window
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		//capture message from webpage
		String message = driver.findElement(By.xpath("//p[@id='result']")).getText();
		System.out.println(message);
		Thread.sleep(3000);
		driver.quit();
	}

}
