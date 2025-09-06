package qedge.july25;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Collection_CheckBoxes {

	public static void main(String[] args) throws Throwable {
   WebDriver driver = new ChromeDriver();
   driver.manage().window().maximize();
   driver.get("https://www.irctc.co.in/nget/train-search");
   Thread.sleep(3000);
   driver.findElement(By.xpath("//button[normalize-space()='OK']")).click();
   List<WebElement> all_checks = driver.findElements(By.xpath("//label[@class='css-label_c t_c']"));
   System.out.println("No of check boxes are ::"+ all_checks.size());
   for (WebElement each : all_checks)
   {
	System.out.println(each.getText());
}
   Thread.sleep(2000);
	driver.quit();

	}

}
