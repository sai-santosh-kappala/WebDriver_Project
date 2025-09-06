package qedge.july17;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_windows1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://gmail.com");
		Thread.sleep(3000);
		//get parent window id
		String parent_id = driver.getWindowHandle();
		System.out.println(parent_id);
		//clik three links to open in new tabs
		driver.findElement(By.linkText("Help")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Privacy")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Terms")).click();
		//get collection of all windows id including parent id
		Set<String> all_wind = driver.getWindowHandles();
		System.out.println(all_wind);
		for (String each : all_wind) {
			//parent id should not equal to child ids
			if (!parent_id.equals(each)) {
			//switch to each window and get title and close
			driver.switchTo().window(each);
			System.out.println(driver.getTitle());
			Thread.sleep(5000);
			driver.close();

		}
	}
	//switch to parent window
			driver.switchTo().window(parent_id);
			System.out.println(driver.getTitle());
			Thread.sleep(5000);
			driver.quit();


}
	}



