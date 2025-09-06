package qedge.july25;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Footer_Links {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		//get collection of footer links which are at bottom
		List<WebElement> all_links = driver.findElements(By.xpath("//div[@id='pageFooterChildren']/ul/li"));
		System.out.println("No of footer links are ::"+all_links.size());
		for (WebElement each : all_links)
		{
			System.out.println(each.getText());
			
		}
		Thread.sleep(3000);
		driver.quit();

	}

}
