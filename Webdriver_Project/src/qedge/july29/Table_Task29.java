package qedge.july29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Table_Task29 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("http://orangehrm.qedgetech.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@id='txtUsername']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("Qedge123!@#");
		driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		driver.findElement(By.linkText("Admin")).click();
		driver.findElement(By.name("btnAdd")).click();
		Actions ac = new Actions(driver);
		driver.findElement(By.id("systemUser_employeeName_empName")).sendKeys("r");
		ac.sendKeys(Keys.ARROW_DOWN).perform();
		for (int i=1;i<=3;i++)
		{
			Thread.sleep(2000);
			ac.sendKeys(Keys.ARROW_DOWN).perform();
		}
		ac.sendKeys(Keys.ENTER).perform();
		driver.findElement(By.name("systemUser[userName]")).sendKeys("Santosh786");
		driver.findElement(By.id("systemUser_password")).sendKeys("Qedge123!@#");
		driver.findElement(By.id("systemUser_confirmPassword")).sendKeys("Qedge123!@#");
		Thread.sleep(3000);
		driver.findElement(By.id("btnSave")).click();
		driver.findElement(By.linkText("Admin")).click();
		driver.findElement(By.id("searchSystemUser_userName")).sendKeys("Santosh786");
		String Usr_Name = driver.findElement(By.name("searchSystemUser[userName]")).getAttribute("value");
		driver.findElement(By.id("searchBtn")).click();
		WebElement webtable = driver.findElement(By.id("resultTable"));
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		boolean Item_Exist = false;
		for (int i = 1; i < rows.size(); i++) 
		{
			List<WebElement> cols= rows.get(i).findElements(By.tagName("td"));
			if (cols.get(1).getText().equals(Usr_Name))
			{
				Item_Exist = true;
				break;
			}
		}
		if (Item_Exist)
		{
			System.out.println("UserName added success"+"Test Pass");
		}
		else
		{
			System.out.println("UserName added UnSuccess"+"Test Faile");

		}
		Thread.sleep(3000);
		driver.quit();

	}

}
