package qedge.july10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_methods {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.google.com/");
		System.out.println("PageTitle [1]"+ driver.getTitle());
		Thread.sleep(3000);
		//Click on gmail link in google page
		driver.findElement(By.linkText("Gmail")).click();
		System.out.println("PageTitle [2]"+ driver.getTitle());
		Thread.sleep(3000);
		// Click back button
		driver.navigate().back();
		System.out.println("PageTitle [3]"+ driver.getTitle());
		Thread.sleep(3000);
		// Click forward button in browser	
		driver.navigate().forward();
		System.out.println("PageTitle [4]"+ driver.getTitle());
		Thread.sleep(3000);
		//reload page 
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.quit();

	}

}
