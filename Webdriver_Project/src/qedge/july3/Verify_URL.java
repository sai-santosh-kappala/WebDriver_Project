package qedge.july3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_URL {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.google.com/");
		Thread.sleep(2000);
		String Expected ="https://";
		String Actual =driver.getCurrentUrl();
		if (Actual.startsWith(Expected))
		{
			System.out.println("url is secured "+Expected+"   "+Actual+"  "+"Test pass");
		}
		else
		{
			System.out.println("url is not secured "+Expected+"   "+Actual+"  "+"Test fails");
		}
		Thread.sleep(2000);
		driver.quit();

	}

}
