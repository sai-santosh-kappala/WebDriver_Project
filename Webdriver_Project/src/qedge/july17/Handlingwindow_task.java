package qedge.july17;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlingwindow_task {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create new account")).click();
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		driver.findElement(By.linkText("Terms")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Privacy Policy")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Cookies Policy")).click();
		Thread.sleep(3000);
		Set<String>All_winds=driver.getWindowHandles();
		System.out.println(All_winds);
		Thread.sleep(3000);
		for (String each : All_winds) {
			if (!parent.equals(each)) {
				driver.switchTo().window(each);
				System.out.println(driver.getTitle());
				Thread.sleep(3000);
				driver.close();
			}
			
		}
		driver.switchTo().window(parent);
		System.out.println(driver.getTitle());
		Thread.sleep(4000);
		driver.quit();

	}

}
