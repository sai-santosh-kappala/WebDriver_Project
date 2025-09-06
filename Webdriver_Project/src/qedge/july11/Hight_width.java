package qedge.july11;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hight_width {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("http://orangehrm.qedgetech.com/");
		Thread.sleep(3000);
		WebElement element_siz = driver.findElement(By.xpath("//input[@id='txtUsername']"));
		Dimension size = element_siz.getSize();
		int height = size.getHeight();
		int width = size.getWidth();
		System.out.println("Hight:   "+ height);
		System.out.println("Width:   "+ width);
		Thread.sleep(3000);
		driver.quit();
		

	}

}
