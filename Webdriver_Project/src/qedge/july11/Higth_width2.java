package qedge.july11;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Higth_width2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("http://orangehrm.qedgetech.com/");
		Thread.sleep(3000);
		WebElement username = driver.findElement(By.xpath("//input[@id='txtUsername']"));
		Dimension din = username.getSize();
		System.out.println("Username Box - Height: " + din.height + ", Width: " + din.width);
		WebElement loginbut = driver.findElement(By.xpath("//input[@id='btnLogin']"));
		Dimension dim = loginbut.getSize();
		System.out.println("Login Button - Height: " + dim.height + ", Width: " + dim.width);
		Thread.sleep(3000);
		driver.quit();
		

	}

}
