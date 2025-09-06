package qedge.july15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Alert4 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://flights.qedgetech.com//");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='Email ID']")).sendKeys("ranga1@qedgetech.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Admin@123");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='Flight Bookings']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//tbody/tr[2]/td[10]/a[3]")).click();
		Thread.sleep(6000);
		String alert_mess = driver.switchTo().alert().getText();
		System.out.println(alert_mess);
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		String message = driver.findElement(By.xpath("//h4[normalize-space()='Order has been deleted!']")).getText();
		System.out.println(message);
		Thread.sleep(3000);
		driver.quit();

	}

}
