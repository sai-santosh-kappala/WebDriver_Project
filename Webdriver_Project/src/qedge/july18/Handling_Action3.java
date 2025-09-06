package qedge.july18;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_Action3 {

	public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.navigate().to("https://www.irctc.co.in/nget/train-search");
	Thread.sleep(2000);
	Actions ac = new Actions(driver);
	ac.moveToElement(driver.findElement(By.xpath("//button[normalize-space()='OK']"))).click().perform();
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//input[@class='ng-tns-c58-8 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted'])[1]")).sendKeys("b");
	Thread.sleep(2000);
	for (int i=1;i<=4;i++)
	{
		Thread.sleep(2000);
		ac.sendKeys(Keys.ARROW_DOWN).perform();
	}
	Thread.sleep(2000);
	ac.sendKeys(Keys.ENTER).build().perform();
	driver.findElement(By.xpath("(//input[@class='ng-tns-c58-9 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted'])[1]")).sendKeys("c");
	Thread.sleep(2000);
	for (int i=1;i<=4;i++)
	{
		Thread.sleep(2000);
		ac.sendKeys(Keys.ARROW_DOWN).perform();
	}
	ac.sendKeys(Keys.ENTER).build().perform();
	Thread.sleep(2000);
	ac.moveToElement(driver.findElement(By.xpath("//button[normalize-space()='Search']"))).click().perform();
	Thread.sleep(2000);
	driver.quit();
	

	}

}
