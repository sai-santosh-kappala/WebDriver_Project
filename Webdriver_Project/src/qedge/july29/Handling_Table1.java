package qedge.july29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Table1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("http://orangehrm.qedgetech.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@id='txtUsername']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys("Qedge123!@#");
		driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		driver.findElement(By.linkText("PIM")).click();
		driver.findElement(By.xpath("//input[@name='btnAdd']")).click();
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("santosh");
		driver.findElement(By.xpath("//input[@name='middleName']")).sendKeys("sai");
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys("kappala");
		String Emp_Id = driver.findElement(By.name("employeeId")).getAttribute("value");
		driver.findElement(By.id("btnSave")).click();
		driver.findElement(By.id("menu_pim_viewEmployeeList")).click();
		driver.findElement(By.id("empsearch_id")).sendKeys(Emp_Id);
		driver.findElement(By.id("searchBtn")).click();
		WebElement webtable = driver.findElement(By.id("resultTable"));
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		boolean Item_Exist= false;
		for (int i = 1; i < rows.size(); i++)
		{
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			if (cols.get(1).getText().equals(Emp_Id))
			{
				Item_Exist = true;
						break;
			}
		}
		if (Item_Exist) 
		{
			System.out.println("Emp Id added success"+"Test pass");
		} 
		else
		{
			System.out.println("Emp id added Unsuccess "+"Test faile");

		}
		
		Thread.sleep(5000);
		driver.quit();
	}

}
