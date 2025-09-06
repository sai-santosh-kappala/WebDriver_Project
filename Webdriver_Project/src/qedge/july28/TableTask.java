package qedge.july28;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableTask {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://money.rediff.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='linkcolor bold selected']")).click();
		driver.findElement(By.xpath("//a[text()='Sectors']")).click();
		//store table into webtable
		WebElement webtable = driver.findElement(By.className("dataTable"));
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		int row = rows.size()-1;
		System.out.println("No of rows are ::"+ row);
		for (int i = 1; i <rows.size(); i++) 
		{
			List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));
			System.out.println("row No."+i+"column size"+columns.size());
		}
		driver.quit();
		

	}

}
