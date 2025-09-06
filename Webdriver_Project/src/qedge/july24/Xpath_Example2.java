package qedge.july24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Xpath_Example2 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://flights.qedgetech.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[starts-with(text(),'Regi')]")).click();
		driver.findElement(By.xpath("(//form[@name='submenus']//following::input)[1]")).sendKeys("Santosh");
		driver.findElement(By.xpath("(//form[@name='submenus']//following::input)[2]")).sendKeys("098765432");
		driver.findElement(By.xpath("(//form[@name='submenus']//following::input)[3]")).sendKeys("tst87@gmail.com");
		driver.findElement(By.xpath("(//form[@name='submenus']//following::input)[5]")).sendKeys("santosh@123");
		driver.findElement(By.xpath("(//form[@name='submenus']//following::input)[6]")).sendKeys("20-12-1987");
		new Select(driver.findElement(By.xpath("(//form[@name='submenus']//following::select)[1]"))).selectByIndex(1);
		driver.findElement(By.xpath("(//form[@name='submenus']//following::input)[7]")).click();
		driver.findElement(By.xpath("(//form[@name='submenus']//following::input)[8]")).click();
		Thread.sleep(5000);
		driver.quit();
		
    }
}