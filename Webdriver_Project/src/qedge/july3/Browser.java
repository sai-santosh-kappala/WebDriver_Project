package qedge.july3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
//import org.openqa.selenium.edge.EdgeDriver;

public class Browser {

	public static void main(String[] args) throws Throwable  { 
		//create instant object 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		// delete all cookies
		driver.manage().deleteAllCookies();
		// launch url
		driver.get("https://www.flipkart.com/");
		//suspend tool for 2 seconds 
		Thread.sleep(2000);
		// print title and length of the title 
		String pagetitle= driver.getTitle();
		System.out.println(pagetitle);
		System.out.println(pagetitle.length());
		// print URL and leangth of the url 
		String div_url =driver.getCurrentUrl();
		System.out.println(div_url);
		System.out.println(div_url.length());
		//suspend tool for 5 seconds 
		Thread.sleep(5000);
		// kill browser
		driver.quit();

	}

}


