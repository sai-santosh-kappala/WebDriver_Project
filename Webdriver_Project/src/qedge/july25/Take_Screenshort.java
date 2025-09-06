package qedge.july25;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Take_Screenshort {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(2000);
		//create java time stamp
		Date date = new Date();
		DateFormat df = new SimpleDateFormat("YYYY_MM_dd");
		String datef = df.format(date);
		//
		//Take screen shot and sore into one variable
		File screen = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//copy screen short into local system
		FileUtils.copyFile(screen, new File("C:/slenium/"+datef+"homepage.png"));
		driver.quit();


	}

}
