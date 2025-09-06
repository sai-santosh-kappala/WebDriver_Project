package qedge.August1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");
		//create one object for wait class
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		//wait until create new accout is clicable
		mywait.until(ExpectedConditions.elementToBeClickable(By.linkText("Create new account")));
		driver.findElement(By.linkText("Create new account")).click();
		//Wait until firt name text boxe is visible 
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[contains(@class,'inputtext')])[1]")));
		driver.findElement(By.xpath("(//input[contains(@class,'inputtext')])[1]")).sendKeys("Santosh");

	}

}
