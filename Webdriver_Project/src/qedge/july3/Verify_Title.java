package qedge.july3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Title {

	public static void main(String[] args) throws Throwable {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.google.com/");
		Thread.sleep(5000);
		String Expected = "google";
		//get Title runtime
		String Actual=driver.getTitle();
		//verify title 
		if (Actual.equalsIgnoreCase(Expected))
		{
			System.out.println("Title is matching      "+ Expected+"  "+Actual+" "+"test pass" );
		}
		else
		{
			System.out.println("Title is not matching    "+Expected+""+Actual+""+"Test fails");
		}
		
		Thread.sleep(2000);
		driver.quit();
		

	}

}
