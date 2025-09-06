package qedge.july22;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_JavaScript {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.location ='http://orangehrm.qedgetech.com/'");
		Thread.sleep(2000);
		js.executeScript("document.querySelector ('#txtUsername').value='Admin'");
		js.executeScript("document.getElementById('txtPassword').value='Qedge123!@#'");
		js.executeScript("document.querySelector('#btnLogin').click()");
		Thread.sleep(2000);
		String Expected = "dashboard";
		String Actual = js.executeScript("return document.URL").toString();
		if (Actual.contains(Expected))
		{
			System.out.println("Login Success::"+"Test Pass");
		}
		else 
		{
			String Err_mess=js.executeScript("return document.querySelector('#spanMessage').innerHTML").toString();
			System.out.println(Err_mess+"  "+"Test Fail");
		}
		Thread.sleep(2000);
		driver.quit();
	
	}

}
