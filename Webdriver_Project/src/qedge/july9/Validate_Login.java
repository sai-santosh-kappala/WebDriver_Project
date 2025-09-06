package qedge.july9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Validate_Login {

	private static final String expexted = null;

	public static void main(String[] args) throws Throwable {
		// store login Username and password into array
		String login [][]= {{"Admin","Qedge123!@#"},
				             {"Test","Qedge123!@#"},
				             {"Admin","Qedge"},
				             {"  ","Qedge123!@#"},
				             {"Admin","   "},
				             {"Admin","Qedge123!@#"}};
		for (int i=0;i  < login.length; i++)
		{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("http://orangehrm.qedgetech.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='txtUsername']")).sendKeys(login[i][0]);// i is all rows 0 is first cell
		driver.findElement(By.xpath("//input[@id='txtPassword']")).sendKeys(login[i][1]);// i is all rows 1 is second cell
		driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		Thread.sleep(3000);
		String expected ="dashboard";
		String Actual = driver.getCurrentUrl();
		
		if (Actual.contains(expected))
		{
			System.out.println( expected +"     "+Actual+ "login success     "+ "Test pass");
		}
		else
		{
		  // capter error message 
			String erro_mess =driver.findElement(By.xpath("//span[@id='spanMessage']")).getText();
			System.out.println(expected +"      "+ Actual+"      "+erro_mess+"  "+" test fail");
		}
		driver.quit();

		

	}
	
}
}