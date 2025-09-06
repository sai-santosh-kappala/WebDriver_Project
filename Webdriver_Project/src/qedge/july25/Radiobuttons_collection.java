package qedge.july25;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobuttons_collection {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		//get collection of radio buttons in web page
		List<WebElement> all_radios = driver.findElements(By.xpath("//div[contains (@class,'fareCardItem')]"));	
		System.out.println("No of radio buttons are ::"+all_radios.size());
		for (WebElement each : all_radios)
		{
			System.out.println(each.getText());
		}
		Thread.sleep(3000);
		driver.quit();
		

	}

}
