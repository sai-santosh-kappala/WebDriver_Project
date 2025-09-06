package qedge.july14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Verify_item {

	public static void main(String[] args) throws Throwable {
		String Expected_item = "Baby";
		Boolean item_existe= false;
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		Select listbox = new Select(driver.findElement(By.id("searchDropdownBox")));
		List<WebElement> All_items = listbox.getOptions();
		System.out.println("No of list items  :"+ All_items.size());
		for (WebElement each : All_items) {
			//get each item from list 
			String Actual_items = each.getText();
			Thread.sleep(2000);
			System.out.println(Actual_items);
			if (Actual_items.equalsIgnoreCase(Expected_item))
			{
			item_existe=true;
			break;	
			}
		}
		if (item_existe) {
			System.out.println("Items present in listbox   :" +"Test Pass");
		}
		else
		{
		System.out.println("items not present in listbox   :" + "Test Fails");	
		}
		Thread.sleep(2000);
		driver.quit();
		
		
		
		

	}

}
