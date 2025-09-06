package qedge.july31;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender2 {

	public static void main(String[] args) throws Throwable {
		String dob = "20/November/2004";
		String ver[] = dob.split("/"); 
		String date = ver[0];
		String month = ver[1];
		String year = ver[2];
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://jqueryui.com/");
		driver.findElement(By.linkText("Datepicker")).click();
		driver.switchTo().frame(0);
		driver.findElement(By.id("datepicker")).click();
		String calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		while (! calyear.equals(year)) 
		{//click previous button 
			driver.findElement(By.xpath("//span[text()='Prev']")).click();
			calyear = driver.findElement(By.className("ui-datepicker-year")).getText();
		}
		String calmonth= driver.findElement(By.className("ui-datepicker-month")).getText();
		while (! calmonth.equalsIgnoreCase(month))
		{//click previous button 
			driver.findElement(By.xpath("//span[text()='Prev']")).click();
			calmonth= driver.findElement(By.className("ui-datepicker-month")).getText();
		}
		WebElement webtable = driver.findElement(By.className("ui-datepicker-calendar"));
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		for (WebElement eachrow : rows) 
		{
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			for (WebElement eachcell: cols) 
			{
				if (eachcell.getText().equals(date)) 
				{
					eachcell.click();
				}
			}
		}
		Thread.sleep(4000);
		driver.quit();
		
	}

}
