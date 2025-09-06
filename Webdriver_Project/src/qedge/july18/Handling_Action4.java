package qedge.july18;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_Action4 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://google.com");
		Thread.sleep(5000);
		//create object for actions class
		Actions ac = new Actions(driver);
		driver.findElement(By.name("q")).sendKeys("Selenium openings");
		//press arrow down key in key board for 6 times
		for (int i=1; i<=6 ;i++)
		{
			Thread.sleep(3000);
			ac.sendKeys(Keys.ARROW_DOWN).perform();
		}
		//press enter key in keyboard
		ac.sendKeys(Keys.ENTER).perform();
		Thread.sleep(3000);
		driver.quit();

		
		 

	}

}
