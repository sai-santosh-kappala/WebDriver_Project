package qedge.july26;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Collection_chechboxtask {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.amazon.in/");
		driver.findElement(By.xpath(" //a[contains(@data-csa-c-content-id,'nav_cs_mobiles')]")).click();
		List<WebElement> all_checks =driver.findElements(By.xpath("//span[text()='Brands']/ancestor::div[@class='a-section a-spacing-none']//ul/li"));
		System.out.println(" No of list boxes are ::"+ all_checks.size());
		for (WebElement each : all_checks)
		{
			System.out.println(each.getText());
		}
		Thread.sleep(3000);
		driver.quit();
		

	}

}
