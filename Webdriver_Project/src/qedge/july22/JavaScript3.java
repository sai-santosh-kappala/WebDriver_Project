package qedge.july22;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript3 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("window.location ='https://jqueryui.com/droppable/'"); 
		Thread.sleep(3000);
		WebElement element = driver.findElement(By.linkText("Tooltip"));
		js.executeScript("document.scrollIntiView",element);
		Thread.sleep(3000);
		js.executeScript("arguments [0].click();",element);

	}

}
