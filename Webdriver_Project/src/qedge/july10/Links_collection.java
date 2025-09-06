package qedge.july10;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links_collection {

	public static void main(String[] args) throws Throwable {
		WebDriver fiber=new ChromeDriver();
		fiber.manage().window().maximize();
		fiber.manage().deleteAllCookies();
		fiber.navigate().to("https://www.facebook.com/");
		Thread.sleep(5000);
		// get collection of hyperlinks in facebook page which are stored into html tag <a>
		List<WebElement> all_links =fiber.findElements(By.tagName("a"));
		System.out.println("No of links are::"+ all_links.size()); 
		Thread.sleep(5000);
		for (WebElement each : all_links) {
			//prict each position link text
			System.out.println(each.getText());
			//print each link url
			System.out.println(each.getAttribute("href"));
			
		}
		fiber.quit();




	}

}
