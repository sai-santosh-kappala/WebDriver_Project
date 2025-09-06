package qedge.july24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Element {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://google.com");
		Thread.sleep(3000);
		String link_tobe_check = "Demo";
		try
		{
			if(driver.findElement(By.linkText(link_tobe_check)).isDisplayed())
			{
		System.out.println(link_tobe_check+" link is present in the page, test pass");
	}
		}
		catch (Throwable e) 
		{
			System.out.println(link_tobe_check+" link is not present in the page, test fail");
			
		}
		Thread.sleep(3000);
		driver.quit();


	}

}
