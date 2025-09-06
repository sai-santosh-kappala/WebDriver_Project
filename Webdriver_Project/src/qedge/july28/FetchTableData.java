package qedge.july28;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTableData {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://money.rediff.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='linkcolor bold selected']")).click();
		driver.findElement(By.xpath("(//a[contains (text(),'Forex')])[1]")).click();
		//print specific row cell data by using get text method 
		String celldata1 = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr[3]/td[1]")).getText();
		String celldata2 = driver.findElement(By.xpath("//table[@class='dataTable']/tbody/tr[3]/td[2]")).getText();
		System.out.println(celldata1);
		System.out.println(celldata2);
		driver.quit();

	}

}
