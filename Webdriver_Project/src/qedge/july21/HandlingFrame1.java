package qedge.july21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingFrame1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://jqueryui.com/droppable/");
		Thread.sleep(2000);
		Actions ac = new Actions(driver);
		//switch to frame
		driver.switchTo().frame(0);//// 0 means first farme
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));
		ac.clickAndHold(source).moveToElement(target).release().perform();
		if (target.getText().contains("Dropped!")){
			System.out.println("Drag drop success::"+"Test Pass");
		} else 
		{
			System.out.println("Drag drop Unsuccess::"+"Test Fail");
		}
		
		//switch back to main html page
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		ac.moveToElement(driver.findElement(By.linkText("Button"))).click().perform();
		Thread.sleep(3000);
		driver.quit();
		
	}

}
