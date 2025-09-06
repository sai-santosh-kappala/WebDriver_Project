package qedge.july23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Xpath_example {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//a[contains(@id,'u_0')])[2]")).click();
		driver.findElement(By.xpath("//input[contains(@name,'first')]")).sendKeys("santosh");
		driver.findElement(By.xpath("//input[contains(@name,'last')]")).sendKeys("123456");
		driver.findElement(By.xpath("(//input[contains(@id,'sex')])[2]")).click();
		new Select(driver.findElement(By.xpath("//select[contains(@id,'day')]"))).selectByIndex(27);
		new Select(driver.findElement(By.xpath("//select[contains(@id,'mon')]"))).selectByIndex(10);
		new Select(driver.findElement(By.xpath("//select[contains(@id,'yea')]"))).selectByVisibleText("2004");
		driver.findElement(By.xpath("(//input[contains(@name,'reg')])[1]")).sendKeys("santosh@gmail.com");
		driver.findElement(By.xpath("(//input[contains(@name,'reg')])[3]")).sendKeys("@123456");
		driver.findElement(By.xpath("(//button[contains(@id,'u_0')])[1]")).click();
	    Thread.sleep(5000);
	    driver.quit();
	    
		
		

	}

}
