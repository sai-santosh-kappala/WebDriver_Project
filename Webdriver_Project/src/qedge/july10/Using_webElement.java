package qedge.july10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Using_webElement {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("http://orangehrm.qedgetech.com/");
		Thread.sleep(2000);
		// Store username object into WebElement
		WebElement username = driver.findElement(By.xpath("//input[@id='txtUsername']"));
		//Clear text in user name in text box
		username.clear();
		// enter user name 
		username.sendKeys("Admin");
		//Capture username value
		String element_user = username.getAttribute("value");
		System.out.println( element_user );
		// store Password textbox into WebElement 
		WebElement password = driver.findElement(By.xpath("//input[@id='txtPassword']"));
		// clear text in password in textbox
		password.clear();
		//enter password
		password.sendKeys("Qedge123!@");
		// Capture password value
		String pass_element = password.getAttribute("value");
		System.out.println(pass_element);
		// Store login button into webwlement
		WebElement submitbut =driver.findElement(By.xpath("//input[@id='btnLogin']"));
		//
		submitbut.click();
		Thread.sleep(3000);
		//Validation
		String Expected ="dashboard";
		String Actual =driver.getCurrentUrl();
		
		if (Actual.contains(Expected)) {
		
			System.out.println(Expected+"   "+Actual+"     "+"Login success       "+ "Test pass" );
		}else{
			//Capture error message 
			String erro_mess = driver.findElement(By.xpath("//span[@id='spanMessage']")).getText();
			System.out.println(Expected +"      "+ Actual+"      "+erro_mess+"           "+" test fail");
		}
		driver.quit();
		

	}

}
