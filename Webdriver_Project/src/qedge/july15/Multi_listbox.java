package qedge.july15;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multi_listbox {

	public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().deleteAllCookies();
	driver.get("file:///C:/Users/HP/Downloads/MultiListboxHtmlpage_lyst1752505570991.html");
	Thread.sleep(3000);
	Select multilistbox = new Select(driver.findElement(By.name("multiSelection")));
	////select 0 to 8 items in multiselection listboxes
	for (int i=0;i<=8;i++)
	{
		Thread.sleep(3000);
		multilistbox.selectByIndex(i);
	}
	//get collection of items which are selected above
	List<WebElement> All_selecteditems= multilistbox.getAllSelectedOptions();
	{
		System.out.println("No of in listbox:     "+ All_selecteditems.size());
		//print each item name which are selected above
		for (WebElement each : All_selecteditems) 
		{
			System.out.println(each.getText());
			
		}
		Thread.sleep(3000);
		driver.quit();
		
	}

	}

}
