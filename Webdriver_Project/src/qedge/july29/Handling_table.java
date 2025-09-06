package qedge.july29;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_table {

	public static void main(String[] args) throws Throwable {
		String Country_name = "canada";
		boolean Country_Exist = false;
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.w3schools.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[text()='HTML']")).click();
		driver.findElement(By.xpath("(//a[contains(text(),'HTML Tables')])[1]")).click();
		driver.findElement(By.xpath("(//a[contains(text(),'HTML Tables')])[2]")).click();
		WebElement webtable = driver.findElement(By.id("customers"));
		List<WebElement> rows = webtable.findElements(By.xpath("//table[@class='ws-table-all']/tbody/tr"));
		int row=rows.size()-1;
		System.out.println("No of rows"+row);
		//iterate all rows
		for (int i = 1; i < rows.size(); i++)
		{
			//get cell collection from each row
			List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
			//iterate all cells
			for (int j = 0; j < cols.size(); j++) 
			{
				//get each cell data
				String celldata = cols.get(j).getText();
				System.out.println(celldata);
				if (celldata.equalsIgnoreCase(Country_name))
				{
					Country_Exist= true	;
					System.out.println("Row No."+i+"   "+"column No."+(j+1));
					}
			}
			System.out.println("=======================================================");	
		}
		if (Country_Exist)
		{
			System.out.println(Country_name+"   "+"Country name Found In table  "+"Test Pass");
		} 
		else 
		{
			System.out.println(Country_name+"   "+"Country name Not Found In table  "+"Test Fail");

		}
		driver.quit();

	}

}
