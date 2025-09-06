package qedge.july22;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript1 {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//Create Object for javaScript executor 
		JavascriptExecutor Js = (JavascriptExecutor) driver;
		//Using javascript launching URL in browser 
		Js.executeScript("window.location= 'https://tatacliq.com'");
		Thread.sleep(3000);
		//Print page title along with length
		String pagetitle = Js.executeScript("return document.title").toString();
		System.out.println(pagetitle);
		System.out.println(pagetitle.length());
		//Print page URL along with length
		String str_url = Js.executeScript("return document.URL").toString();
		System.out.println(str_url);
		System.out.println(str_url.length());
		//print Domain name and length
		String str_domain = Js.executeScript("return document.domain").toString();
		System.out.println(str_domain);
		System.out.println(str_domain.length());
		driver.quit();
		
		

	}

}
