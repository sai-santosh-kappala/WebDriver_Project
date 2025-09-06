package qedge.july28;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountRowCellData {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://money.rediff.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='linkcolor bold selected']")).click();
		driver.findElement(By.xpath("(//a[contains (text(),'Forex')])[1]")).click();
		//store table into webtable 
		WebElement webtable = driver.findElement(By.className("dataTable"));
		//get collection of rows from table which are stored in tr tag 
		List<WebElement> rows= webtable.findElements(By.tagName("tr"));
		int row=rows.size()-1;
		System.out.println("No of rows are ::"+ row);

		//Iterate all rows
		for (int i = 1; i <rows.size(); i++)
		{
			//get each row cell size
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			//print each row cell size
			System.out.println("row No."+i+"    "+"Column size"+cols.size());
		}
		
		driver.quit();


	}

}
