package qedge.july19;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.ebay.com/");
		Thread.sleep(2000);
		
		
		Actions ac = new Actions(driver);
		
		//mouse over to men
		ac.moveToElement(driver.findElement(By.xpath("(//a[contains(text(),'Electronics')])[1]"))).perform();
		Thread.sleep(2000);
		
		//mouse over to t-shirts and right click
		ac.moveToElement(driver.findElement(By.linkText("Apple")));
		ac.contextClick().perform();
		Thread.sleep(2000);
		
		//create object for robot class
		Robot r = new Robot();
		
		//press down arrow in right click window
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		r.keyPress(KeyEvent.VK_ENTER);
		
		//get collection of all windows
		Set<String> allwins =  driver.getWindowHandles();
		Object windows []= allwins.toArray();
		String win1 = windows [0].toString();
		String win2 = windows [1].toString();
		
		//switch to child window and get collection
		driver.switchTo().window(win2);
		Thread.sleep(2000);
		
		//get collection of links which are stored in to html tag a
		List<WebElement> All_links = driver.findElements(By.tagName("a"));
		System.out.println(All_links.size());
		Thread.sleep(2000);
		
		//print each link name
		for (WebElement each : All_links)
		{
			System.out.println(each.getText());
			
		}
		driver.close();
		Thread.sleep(2000);
		driver.switchTo().window(win1);
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.quit();
		
	}

}

