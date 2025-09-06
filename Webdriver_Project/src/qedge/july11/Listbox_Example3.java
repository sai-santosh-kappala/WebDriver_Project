package qedge.july11;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox_Example3 {

	public static void main(String[] args) throws Throwable {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create new account")).click();
		//store day,month and year listboxes into select class
		Select daylist= new Select(driver.findElement(By.id("day")));
		Select yearlist = new Select(driver.findElement(By.id("year")));
		//select eacch item in three listboxes using selectByIndex Method
				daylist.selectByValue("29");
				Thread.sleep(5000);
				yearlist.selectByValue("1982");
				Thread.sleep(5000);
				driver.quit();

		

	}

}
