package qedge.july28;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableTask2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://money.rediff.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@class='linkcolor bold selected']")).click();
		driver.findElement(By.xpath("//a[text()='Sectors']")).click();
		WebElement webtable = driver.findElement(By.className("dataTable"));
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		int row=rows.size()-1;
		System.out.println("No of rows::"+row);
		List<WebElement> columns = rows.get(10).findElements(By.tagName("td"));
		String Indices = columns.get(0).getText();
		String Indices1 = columns.get(1).getText();
		String Indices2 = columns.get(2).getText();
		String Indices3 = columns.get(3).getText();
		String Indices4 = columns.get(4).getText();
		String Indices5 = columns.get(5).getText();
		System.out.println(Indices+"    "+Indices1+"      "+Indices2+"      "+Indices3+"      "+Indices4+"      "+Indices5);
		driver.quit();

	}

}
