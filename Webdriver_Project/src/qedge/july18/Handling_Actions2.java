package qedge.july18;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_Actions2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.ebay.com/");
		Thread.sleep(3000);
		//create object for actions class
		Actions ac = new Actions(driver);
		//click listbox to display items
		ac.moveToElement(driver.findElement(By.className("gh-search-categories"))).click().perform();
		for (int i=1;i<=10;i++)
		{
			Thread.sleep(3000);
			ac.sendKeys(Keys.ARROW_DOWN).perform();
		}
		ac.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(3000);
		driver.quit();

	}

}
