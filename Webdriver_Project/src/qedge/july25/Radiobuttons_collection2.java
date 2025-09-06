package qedge.july25;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobuttons_collection2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[normalize-space()='Create new account'])[1]")).click();
		List<WebElement> all_radio = driver.findElements(By.xpath("//label[@class='_58mt']"));
		System.out.println("No of radio buttons are ::"+ all_radio.size());
		for (WebElement each : all_radio)
		{
			System.out.println(each.getText());
		}
		Thread.sleep(3000);
		driver.quit();
		

	}

}
