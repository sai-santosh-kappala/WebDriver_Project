package qedge.july19;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Multipe_Actions {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.myntra.com/");
		Thread.sleep(2000);
		Actions ac =new Actions(driver);
		//mouse over to men
		ac.moveToElement(driver.findElement(By.xpath("//a[@class='desktop-main'][normalize-space()='Men']"))).perform();
		Thread.sleep(2000);
		//mouse hover to tshirts and click
		ac.moveToElement(driver.findElement(By.linkText("T-Shirts"))).perform();
		ac.click().perform();
		Thread.sleep(2000);
		//mouse hover to kids
		ac.moveToElement(driver.findElement(By.xpath("//a[@class='desktop-main'][normalize-space()='Kids']")));
		ac.perform();
		Thread.sleep(2000);
		//mouse hover to jeans
		ac.moveToElement(driver.findElement(By.linkText("Jeans")));
		ac.click().perform();
		Thread.sleep(2000);
		driver.quit();
	}

}
