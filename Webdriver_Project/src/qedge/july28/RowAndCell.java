package qedge.july28;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RowAndCell {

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
		List<WebElement> rows = webtable.findElements(By.tagName("tr"));
		int row=rows.size()-1;
		System.out.println("No of rows ::"+row);
		List<WebElement> colume = rows.get(20).findElements(By.tagName("td"));
		String cname = colume.get(0).getText();
		String crate = colume.get(1).getText();
		System.out.println(cname+"       "+crate );
		driver.quit();
	}

}
