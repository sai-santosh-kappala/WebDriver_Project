package qedge.july29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handling_calentdr1 {

	public static void main(String[] args) throws Throwable {
		String dob = "20-Nov-1986";
		String temp[]=dob.split("-");
		String date =temp [0];
		String month = temp [1];
		String year = temp [2];
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://flights.qedgetech.com/");
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("popupDatepicker")).click();
		//select year from calender
		new Select(driver.findElement(By.className("ui-datepicker-year"))).selectByVisibleText(year);
		//select month from calender
		new Select(driver.findElement(By.className("ui-datepicker-month"))).selectByVisibleText(month);
		Thread.sleep(3000);
		WebElement webtable = driver.findElement(By.className("ui-datepicker-calendar"));
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		for (WebElement eachrow : rows)
		{
			List<WebElement> cols = eachrow.findElements(By.tagName("td"));
			for (WebElement eachcell: cols) {
				if (eachcell.getText().equals(date))
				{
					eachcell.click();
				}
				
			}
		}
	}

}
