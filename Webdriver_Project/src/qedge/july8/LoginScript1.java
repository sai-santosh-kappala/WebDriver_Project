package qedge.july8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginScript1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://flights.qedgetech.com//");
		Thread.sleep(3000);
		driver.findElement(By.name("email")).sendKeys("ranga1@qedgetech.com");
		driver.findElement(By.name("password")).sendKeys("Admin@123");
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}
