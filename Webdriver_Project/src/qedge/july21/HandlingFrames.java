package qedge.july21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrames {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://timesofindia.indiatimes.com/");
		Thread.sleep(2000);
		//get collection of iframes which are stored into htm tag iframe
		List<WebElement> All_frames = driver.findElements(By.tagName("ifram"));
		System.out.println(All_frames.size());
		driver.switchTo().frame(0);
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.quit();
	}

}
