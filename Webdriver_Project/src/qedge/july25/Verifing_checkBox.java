package qedge.july25;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verifing_checkBox {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(5000);
		//verify checkbox is checked or uncheked
		WebElement element = driver.findElement(By.id("remember"));
		boolean value = element.isSelected();
		System.out.println(value);
		if(value)
		{
			element.click();
		}
	}

}


