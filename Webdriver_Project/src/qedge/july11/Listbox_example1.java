package qedge.july11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox_example1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create new account")).click();
		//store day,month and year listboxes into select class
		Select daylist= new Select(driver.findElement(By.id("day")));
		Select monthlist = new Select (driver.findElement(By.id("month")));
		Select yearlist = new Select(driver.findElement(By.id("year")));
		//select one item in each listbox using selectByVisibleText method
		daylist.selectByVisibleText("25");
		Thread.sleep(3000);
		monthlist.selectByVisibleText("Aug");
		Thread.sleep(3000);
		yearlist.selectByVisibleText("1986");
		Thread.sleep(3000);
		driver.quit();
		
		


	}

}
