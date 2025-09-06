package qedge.july11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox_Example2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create new account")).click();
		//store day,month and year listboxes into select class
		Select daylist= new Select(driver.findElement(By.id("day")));
		Select monthlist = new Select(driver.findElement(By.id("month")));
		Select yearlist = new Select(driver.findElement(By.id("year")));
		//select one index number in each listbox using selectindex method
		daylist.selectByIndex(25);//25 is position number
		System.out.println(daylist.getFirstSelectedOption().getText());
		Thread.sleep(3000);
		monthlist.selectByIndex(11);//11 is a position
		System.out.println(monthlist.getFirstSelectedOption().getText());
		Thread.sleep(3000);
		yearlist.selectByIndex(70);//70 is a position of year 
	     System.out.println(yearlist.getFirstSelectedOption().getText());
		Thread.sleep(3000);
		driver.quit();
		
		
		
	}

}
