package qedge.july28;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTabaledata {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://money.rediff.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='linkcolor bold selected']")).click();
		driver.findElement(By.xpath("(//a[contains (text(),'Forex')])[1]")).click();
		//store table into webelement
		WebElement webtable = driver.findElement(By.className("dataTable"));
		//get rows collection
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		//iterate all rows 
		for (WebElement eachrow : rows)
		{ 
			//get columns collection from each row
			List<WebElement> columns = eachrow.findElements(By.tagName("td"));
			//iterate all cells
			for (WebElement eachcell : columns)
			{
				System.out.print(eachcell.getText()+"     "+"\t");
			}
			System.out.println();
			System.out.println("========================================================");


		}
		driver.quit();

	}

}
