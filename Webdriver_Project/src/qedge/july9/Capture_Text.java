package qedge.july9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Capture_Text {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		//capture gmail text from google page 
		String gmailtext = driver.findElement(By.linkText("Gmail")).getText();
		System.out.println(gmailtext);
		driver.quit();
		
		
		

	}

}
