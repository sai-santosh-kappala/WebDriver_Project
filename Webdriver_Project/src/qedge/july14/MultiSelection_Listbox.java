package qedge.july14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelection_Listbox {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("file:///C:/Users/HP/Downloads/MultiListboxHtmlpage_lyst1752505570991.html");
		Thread.sleep(3000);
		Select multilistbox = new Select(driver.findElement(By.name("multiSelection")));
		// get collection of all items from list box
		List<WebElement>all_items= multilistbox.getOptions();
		{
			System.out.println("No of items in listbox:   "+ all_items.size());
		}
		// print each position itemname
		for (WebElement each : all_items) 
		{
			System.out.println(each.getText());
		}
		//verify listbox is single or multiselection
		Boolean value=multilistbox.isMultiple();
		System.out.println(value);
		//select 0 to 10 items in multiselection listbox
		for (int i=0;i<=10;i++)
		{
			Thread.sleep(2000);
			multilistbox.selectByIndex(i);
		}
		//deselect from selection for above items
		multilistbox.deselectByVisibleText("Yellow");
		Thread.sleep(2000);
		multilistbox.deselectByIndex(0);
		Thread.sleep(2000);
		multilistbox.deselectAll();
		Thread.sleep(2000);
		driver.quit();		
		
	}

}
