package qedge.july18;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handling_Action1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://gmail.com");
		Thread.sleep(3000);
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Create account']"))).click().perform();
		Thread.sleep(2000);
		for (int i=1;i<=3;i++)
		{
			Thread.sleep(2000);
			ac.sendKeys(Keys.ARROW_UP).perform();
		}
		ac.sendKeys(Keys.ENTER).build().perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("santosh");
		ac.moveToElement(driver.findElement(By.xpath("(//span[@class='VfPpkd-vQzf8d'])[1]"))).click().perform();
		Thread.sleep(2000);
		driver.quit();

	}

}
