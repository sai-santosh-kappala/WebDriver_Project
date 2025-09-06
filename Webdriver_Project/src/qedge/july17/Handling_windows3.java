package qedge.july17;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_windows3 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(5000);
		String parent = driver.getWindowHandle();
		driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//label[contains(text(),'FLIGHTS')])[2]")).click();
		driver.findElement(By.xpath("(//label[contains(text(),'HOTELS')])[2]")).click();
		driver.findElement(By.xpath("(//label[normalize-space()='RAIL DRISHTI'])[1]")).click();
		driver.findElement(By.xpath("(//label[normalize-space()='E-CATERING'])[1]")).click();
		//get collection of all window
		Set<String>All_wins= driver.getWindowHandles();
		System.out.println(All_wins);
		Iterator<String> str= All_wins.iterator();
	    while (str.hasNext()) {
			String each = (String) str.next();
			if (!parent.equals(each))
			{
			driver.switchTo().window(each);
			System.out.println(driver.getTitle());
			Thread.sleep(5000);
			driver.close();
			}	
		}
			driver.switchTo().window(parent);
			System.out.println(driver.getTitle());
			Thread.sleep(5000);
			driver.quit();
	
		

	}

}
