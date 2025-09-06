package qedge.july14;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Collection_items {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/r.php?entry_point=login");
		Thread.sleep(3000);
		//store listbox into select class object
		Select element = new Select(driver.findElement(By.id("year")));
		//verify element listbox is single or multi seelction
		boolean value = element.isMultiple();
		//get collection of all items from above listbox
		List<WebElement> All_items = element.getOptions();
		System.out.println("No of items in a listbox : "+ All_items.size());
		for (WebElement each : All_items) {
		
			//print each position item name
			System.out.println(each.getText());
		}
		Thread.sleep(3000);
		driver.quit();
		}
	}

		


	


