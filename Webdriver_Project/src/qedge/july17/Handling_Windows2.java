package qedge.july17;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Windows2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//label[contains(text(),'FLIGHTS')])[2]")).click();
		//get collection of all window
		Set<String> All_winds=driver.getWindowHandles();
		Thread.sleep(3000);
		Object windows []= All_winds.toArray();
		String window1 = windows[0].toString();
		String window2 = windows[1].toString();
		Thread.sleep(3000);
		driver.switchTo().window(window2);
		driver.findElement(By.xpath("//input[@id='defenceForce']")).click();
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.close();
		driver.switchTo().window(window1);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.quit();
		
		
		
		

	}

}
